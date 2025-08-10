package com.forumhub.api.domain.comentario;

import com.forumhub.api.domain.topico.Topico;
import com.forumhub.api.domain.usuario.Usuario;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Table(name = "comentarios")
@Entity(name = "Comentario")
@Getter
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Comentario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String texto;

    @Column(name = "data_criacao")
    private LocalDateTime dataCriacao = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "topico_id")
    private Topico topico;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id")
    private Usuario autor;

    public Comentario(DadosCadastroComentario dados, Topico topico, Usuario autor) {
        this.texto = dados.texto();
        this.topico = topico;
        this.autor = autor;
        this.dataCriacao = LocalDateTime.now();
    }
}
