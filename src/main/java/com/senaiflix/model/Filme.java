package com.senaiflix.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Table(name = "filmes")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Filme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(nullable = false)
    private String diretor;

    @Column(nullable = false)
    private String genero;

    @Column(name = "pais_origem")
    private String paisOrigem;

    @Column(nullable = false, name = "ano_lancamento")
    private Integer anoLancamento;

    @Column(nullable = false, name = "duracao_minutos")
    private Integer duracaoMinutos;

    @Column(name = "nota_avaliacao", precision = 3, scale = 1)
    private BigDecimal notaAvaliacao;
}
