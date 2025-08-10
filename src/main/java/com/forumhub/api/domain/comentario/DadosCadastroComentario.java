package com.forumhub.api.domain.comentario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosCadastroComentario(
        @NotBlank
        String texto,

        @NotNull
        Long topicoId
) {
}

