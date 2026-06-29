package br.com.senai.produtos.dto;

import java.util.List;

public class AdicionarEquipamentosDTO {

    private List<Long> equipamentosIds;

    public AdicionarEquipamentosDTO() {
    }

    public List<Long> getEquipamentosIds() {
        return equipamentosIds;
    }

    public void setEquipamentosIds(List<Long> equipamentosIds) {
        this.equipamentosIds = equipamentosIds;
    }
}
