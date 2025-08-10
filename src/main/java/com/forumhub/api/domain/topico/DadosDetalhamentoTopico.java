package com.forumhub.api.domain.topico;

import java.time.LocalDateTime;

/**
 * DTO para retornar os detalhes de um tópico
 */
public record DadosDetalhamentoTopico(
        Long id,
        String titulo,
        String mensagem,
        LocalDateTime dataCriacao,
        StatusTopico status,
        String autor,
        String curso) {

    /**
     * Construtor que recebe um objeto Topico e extrai seus dados
     * @param topico O tópico a ser convertido para DTO
     */
    public DadosDetalhamentoTopico(Topico topico) {
        this(
            topico.getId(),
            topico.getTitulo(),
            topico.getMensagem(),
            topico.getDataCriacao(),
            topico.getStatus(),
            topico.getAutor().getUsername(),
            topico.getCurso()
        );
    }
}
