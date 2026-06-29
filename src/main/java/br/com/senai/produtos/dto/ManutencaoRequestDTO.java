package br.com.senai.produtos.dto;

import java.util.List;

public class ManutencaoRequestDTO {

    private String descricao;
    private List<Long> equipamentosIds;

    public ManutencaoRequestDTO() {
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public List<Long> getEquipamentosIds() {
        return equipamentosIds;
    }

    public void setEquipamentosIds(List<Long> equipamentosIds) {
        this.equipamentosIds = equipamentosIds;
    }
}