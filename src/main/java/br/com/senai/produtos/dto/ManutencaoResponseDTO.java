package br.com.senai.produtos.dto;

import br.com.senai.produtos.entity.StatusManutencao;

import java.time.LocalDate;
import java.util.List;

public class ManutencaoResponseDTO {

    private Long id;
    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private StatusManutencao status;
    private List<String> equipamentos;

    public ManutencaoResponseDTO() {
    }

    public ManutencaoResponseDTO(Long id,
                                 String descricao,
                                 LocalDate dataInicio,
                                 LocalDate dataFim,
                                 StatusManutencao status,
                                 List<String> equipamentos) {
        this.id = id;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.status = status;
        this.equipamentos = equipamentos;
    }

    public Long getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public StatusManutencao getStatus() {
        return status;
    }

    public List<String> getEquipamentos() {
        return equipamentos;
    }
}
