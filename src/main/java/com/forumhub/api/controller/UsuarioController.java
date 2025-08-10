package com.forumhub.api.controller;

import com.forumhub.api.domain.usuario.DadosCadastroUsuario;
import com.forumhub.api.domain.usuario.PerfilUsuario;
import com.forumhub.api.domain.usuario.Usuario;
import com.forumhub.api.domain.usuario.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * Controlador responsável pelo cadastro de usuários
 */
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid DadosCadastroUsuario dados, UriComponentsBuilder uriBuilder) {
        if (repository.findByLogin(dados.login()) != null) {
            return ResponseEntity.badRequest().body("Já existe um usuário com o login informado");
        }

        Usuario usuario = new Usuario(dados.login(), dados.senha(), dados.perfil());
        repository.save(usuario);

        return ResponseEntity.ok("Usuário cadastrado com id: " + usuario.getId());
    }
}
