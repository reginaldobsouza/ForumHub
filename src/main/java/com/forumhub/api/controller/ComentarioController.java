package com.forumhub.api.controller;

import com.forumhub.api.domain.comentario.Comentario;
import com.forumhub.api.domain.comentario.ComentarioRepository;
import com.forumhub.api.domain.comentario.DadosCadastroComentario;
import com.forumhub.api.domain.comentario.DadosDetalhamentoComentario;
import com.forumhub.api.domain.topico.TopicoRepository;
import com.forumhub.api.domain.usuario.Usuario;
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

@RestController
@RequestMapping("/comentarios")
public class ComentarioController {

    @Autowired
    private ComentarioRepository comentarioRepository;

    @Autowired
    private TopicoRepository topicoRepository;

    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid DadosCadastroComentario dados,
                                    UriComponentsBuilder uriBuilder,
                                    @AuthenticationPrincipal Usuario usuario) {

        var topico = topicoRepository.findById(dados.topicoId())
                .orElseThrow(() -> new IllegalArgumentException("Tópico não encontrado"));

        var comentario = new Comentario(dados, topico, usuario);
        comentarioRepository.save(comentario);

        var uri = uriBuilder.path("/comentarios/{id}").buildAndExpand(comentario.getId()).toUri();
        return ResponseEntity.created(uri).body(new DadosDetalhamentoComentario(comentario));
    }

    /**
     * Endpoint para listar comentários de um tópico
     * Acessível para usuários não autenticados
     */
    @GetMapping("/topico/{topicoId}")
    public ResponseEntity<Page<DadosDetalhamentoComentario>> listarPorTopico(
            @PathVariable Long topicoId,
            @PageableDefault(size = 20, sort = {"dataCriacao"}) Pageable paginacao) {

        var page = comentarioRepository.findByTopicoId(topicoId, paginacao)
                .map(DadosDetalhamentoComentario::new);

        return ResponseEntity.ok(page);
    }
}
