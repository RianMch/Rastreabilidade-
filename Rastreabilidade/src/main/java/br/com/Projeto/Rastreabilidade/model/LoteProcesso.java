package br.com.Projeto.Rastreabilidade.model;

import java.math.BigDecimal;
import java.time.Instant;

public class LoteProcesso {
    private Long id;
    private Produto produto;
    private Pessoa  pessoa;
    private Setor setor;
    private LoteProcesso LoteOrigem;

    private BigDecimal quantidadeAtual;
    private Instant inicioProcesso;
    private Instant finalProcesso;

    private String statusProcesso;
}
