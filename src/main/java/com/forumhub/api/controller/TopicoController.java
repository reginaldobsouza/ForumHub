package com.forumhub.api.controller;

import com.forumhub.api.domain.topico.*;
import com.forumhub.api.domain.usuario.Usuario;
import com.forumhub.api.domain.usuario.PerfilUsuario;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Optional;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    /**
     * CREATE (Criar)
     * Padrões corretos:
     * - Usa @PostMapping.
     * - Recebe dados via @RequestBody e valida com @Valid.
     * - Usa @AuthenticationPrincipal para obter o usuário logado de forma segura.
     * - Retorna o status HTTP 201 Created com a URI do novo recurso e o corpo do objeto criado.
     * - A operação é transacional (@Transactional).
     */
    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid DadosCadastroTopico dados, @AuthenticationPrincipal Usuario autor, UriComponentsBuilder uriBuilder) {
        var topico = new Topico(dados.titulo(), dados.mensagem(), autor, dados.curso());
        topicoRepository.save(topico);

        var uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(new DadosDetalhamentoTopico(topico));
    }

    /**
     * READ (Ler) - Listagem
     * Padrões corretos:
     * - Usa @GetMapping.
     * - Implementa paginação com Pageable para evitar sobrecarga no banco de dados.
     * - Mapeia as entidades para DTOs (DadosListagemTopico) para não expor o modelo de domínio.
     * - Retorna o status HTTP 200 OK.
     */
    @GetMapping
    public ResponseEntity<Page<DadosListagemTopico>> listar(@PageableDefault(size = 10, sort = {"dataCriacao"}) Pageable paginacao) {
        var page = topicoRepository.findAll(paginacao).map(DadosListagemTopico::new);
        return ResponseEntity.ok(page);
    }

    /**
     * READ (Ler) - Detalhe
     * Padrões corretos:
     * - Usa @GetMapping com @PathVariable para o ID.
     * - Retorna o status HTTP 200 OK com o objeto detalhado.
     * - Retorna o status HTTP 404 Not Found se o recurso não for encontrado.
     */
    @GetMapping("/{id}")
    public ResponseEntity detalhar(@PathVariable Long id) {
        var topico = topicoRepository.findById(id);
        if (topico.isPresent()) {
            return ResponseEntity.ok(new DadosDetalhamentoTopico(topico.get()));
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * UPDATE (Atualizar)
     * Padrões corretos:
     * - Usa @PutMapping com @PathVariable.
     * - A operação é transacional (@Transactional), o que garante que o JPA/Hibernate
     *   persista as alterações no objeto gerenciado automaticamente (padrão "read-then-write").
     * - Busca o objeto antes de atualizar, garantindo que ele exista.
     * - Retorna o status HTTP 200 OK com o objeto atualizado.
     * - Retorna o status HTTP 404 Not Found se o recurso não for encontrado.
     */
    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity atualizar(@PathVariable Long id, @RequestBody DadosAtualizacaoTopico dados) {
        var optionalTopico = topicoRepository.findById(id);
        if (optionalTopico.isPresent()) {
            var topico = optionalTopico.get();

            // Verifica se a atualização resultaria em um tópico duplicado
            if (dados.titulo() != null && dados.mensagem() != null &&
                !dados.titulo().equals(topico.getTitulo()) &&
                !dados.mensagem().equals(topico.getMensagem()) &&
                topicoRepository.existsByTituloAndMensagem(dados.titulo(), dados.mensagem())) {
                return ResponseEntity.badRequest().body("Não é possível atualizar para um tópico com título e mensagem já existentes.");
            }

            topico.atualizarInformacoes(dados);
            return ResponseEntity.ok(new DadosDetalhamentoTopico(topico));
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * DELETE (Excluir)
     * Padrões corretos:
     * - Usa @DeleteMapping com @PathVariable.
     * - A operação é transacional (@Transactional).
     * - Verifica a autorização do usuário (se é o dono do tópico ou um desenvolvedor).
     * - Retorna o status HTTP 204 No Content em caso de sucesso, que é o padrão para exclusão.
     * - Retorna o status HTTP 404 Not Found se o recurso não for encontrado.
     * - Retorna o status HTTP 403 Forbidden se o usuário não tiver permissão.
     */
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity excluir(@PathVariable Long id, @AuthenticationPrincipal Usuario usuarioLogado) {
        Optional<Topico> optionalTopico = topicoRepository.findById(id);
        if (optionalTopico.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Topico topico = optionalTopico.get();
        // Verifica se o usuário tem permissão para excluir o tópico
        if (!usuarioLogado.getId().equals(topico.getAutor().getId()) &&
            !usuarioLogado.getPerfil().equals(PerfilUsuario.DESENVOLVEDOR)) {
            return ResponseEntity.status(403).body("Você não tem permissão para excluir este tópico.");
        }

        topicoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
