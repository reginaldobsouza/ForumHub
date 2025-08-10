package com.forumhub.api.domain.comentario;

import java.time.LocalDateTime;

public record DadosDetalhamentoComentario(
        Long id,
        String texto,
        LocalDateTime dataCriacao,
        String autor,
        Long topicoId
) {
    public DadosDetalhamentoComentario(Comentario comentario) {
        this(
            comentario.getId(),
            comentario.getTexto(),
            comentario.getDataCriacao(),
            comentario.getAutor().getUsername(),
            comentario.getTopico().getId()
        );
    }
}
