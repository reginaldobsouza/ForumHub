package com.forumhub.api.infra.security;

/**
 * DTO para transportar o token JWT gerado no processo de autenticação
 */
public record DadosTokenJWT(String token) {
}

