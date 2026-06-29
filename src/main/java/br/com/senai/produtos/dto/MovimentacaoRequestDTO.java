package br.com.senai.produtos.dto;

public class MovimentacaoRequestDTO {

    private Long equipamentoId;
    private Long responsavelId;
    private String observacaoRetirada;

    public MovimentacaoRequestDTO() {
    }

    public Long getEquipamentoId() {
        return equipamentoId;
    }

    public void setEquipamentoId(Long equipamentoId) {
        this.equipamentoId = equipamentoId;
    }

    public Long getResponsavelId() {
        return responsavelId;
    }

    public void setResponsavelId(Long responsavelId) {
        this.responsavelId = responsavelId;
    }

    public String getObservacaoRetirada() {
        return observacaoRetirada;
    }

    public void setObservacaoRetirada(String observacaoRetirada) {
        this.observacaoRetirada = observacaoRetirada;
    }
}