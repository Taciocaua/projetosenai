package br.com.senai.produtos.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Equipamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(unique = true)
    private String codigoPatrimonio;

    private String descricao;

    @Enumerated(EnumType.STRING)
    private EstadoConservacao estadoConservacao;

    @Column(nullable = false)
    private Boolean disponivel = true;

    @JsonIgnore
    @ManyToMany(mappedBy = "equipamentos", fetch = FetchType.LAZY)
    private List<Manutencao> manutencoes = new ArrayList<>();

    public Equipamento() {
    }

    public Equipamento(Long id, String nome, String codigoPatrimonio, String descricao,
                       EstadoConservacao estadoConservacao, Boolean disponivel,
                       List<Manutencao> manutencoes) {
        this.id = id;
        this.nome = nome;
        this.codigoPatrimonio = codigoPatrimonio;
        this.descricao = descricao;
        this.estadoConservacao = estadoConservacao;
        this.disponivel = disponivel;
        this.manutencoes = manutencoes;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCodigoPatrimonio() { return codigoPatrimonio; }
    public void setCodigoPatrimonio(String codigoPatrimonio) { this.codigoPatrimonio = codigoPatrimonio; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public EstadoConservacao getEstadoConservacao() { return estadoConservacao; }
    public void setEstadoConservacao(EstadoConservacao estadoConservacao) { this.estadoConservacao = estadoConservacao; }
    public Boolean getDisponivel() { return disponivel; }
    public void setDisponivel(Boolean disponivel) { this.disponivel = disponivel; }
    public List<Manutencao> getManutencoes() { return manutencoes; }
    public void setManutencoes(List<Manutencao> manutencoes) { this.manutencoes = manutencoes; }
}
