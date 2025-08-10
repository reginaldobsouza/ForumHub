package com.forumhub.api.controller;

import com.forumhub.api.domain.usuario.DadosAutenticacao;
import com.forumhub.api.domain.usuario.Usuario;
import com.forumhub.api.infra.security.DadosTokenJWT;
import com.forumhub.api.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AutenticacaoController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity efetuarLogin(@RequestBody @Valid DadosAutenticacao dados) {
        try {
            System.out.println("Tentativa de login para: " + dados.login());
            var authenticationToken = new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());
            var authentication = manager.authenticate(authenticationToken);

            var tokenJWT = tokenService.gerarToken((Usuario) authentication.getPrincipal());
            System.out.println("Login bem-sucedido para: " + dados.login());

            return ResponseEntity.ok(new DadosTokenJWT(tokenJWT));
        } catch (AuthenticationException e) {
            System.out.println("Falha na autenticação para " + dados.login() + ": " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(401).body("Falha na autenticação: " + e.getMessage());
        }
    }
}
