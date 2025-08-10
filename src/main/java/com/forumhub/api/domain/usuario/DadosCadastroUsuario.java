package com.forumhub.api.domain.usuario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO para receber dados de cadastro de usuário
 */
public record DadosCadastroUsuario(
        @NotBlank
        String login,
        @NotBlank
        String senha,
        @NotNull
        PerfilUsuario perfil) {
}
