package br.com.senai.produtos.dto;

import br.com.senai.produtos.entity.EstadoConservacao;

public class EquipamentoResponseDTO {

    private Long id;
    private String nome;
    private String codigoPatrimonio;
    private String descricao;
    private EstadoConservacao estadoConservacao;
    private Boolean disponivel;

    public EquipamentoResponseDTO() {
    }

    public EquipamentoResponseDTO(Long id,
                                  String nome,
                                  String codigoPatrimonio,
                                  String descricao,
                                  EstadoConservacao estadoConservacao,
                                  Boolean disponivel) {

        this.id = id;
        this.nome = nome;
        this.codigoPatrimonio = codigoPatrimonio;
        this.descricao = descricao;
        this.estadoConservacao = estadoConservacao;
        this.disponivel = disponivel;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCodigoPatrimonio() {
        return codigoPatrimonio;
    }

    public String getDescricao() {
        return descricao;
    }

    public EstadoConservacao getEstadoConservacao() {
        return estadoConservacao;
    }

    public Boolean getDisponivel() {
        return disponivel;
    }
}