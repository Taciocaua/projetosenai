package br.com.senai.produtos.dto;

import br.com.senai.produtos.entity.StatusMovimentacao;

import java.time.LocalDate;

public class MovimentacaoResponseDTO {

    private Long id;
    private String equipamento;
    private String responsavel;
    private LocalDate dataRetirada;
    private LocalDate dataDevolucao;
    private StatusMovimentacao status;

    public MovimentacaoResponseDTO(Long id,
                                   String equipamento,
                                   String responsavel,
                                   LocalDate dataRetirada,
                                   LocalDate dataDevolucao,
                                   StatusMovimentacao status) {

        this.id = id;
        this.equipamento = equipamento;
        this.responsavel = responsavel;
        this.dataRetirada = dataRetirada;
        this.dataDevolucao = dataDevolucao;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getEquipamento() {
        return equipamento;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public StatusMovimentacao getStatus() {
        return status;
    }
}