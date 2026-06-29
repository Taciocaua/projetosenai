package br.com.senai.produtos.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Movimentacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "equipamento_id")
    @JsonIgnoreProperties("manutencoes")
    private Equipamento equipamento;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "responsavel_id")
    private Responsavel responsavel;

    private LocalDate dataRetirada;
    private LocalDate dataDevolucao;
    private String observacaoRetirada;
    private String observacaoDevolucao;

    @Enumerated(EnumType.STRING)
    private StatusMovimentacao status;

    public Movimentacao() {
    }

    public Movimentacao(Long id, Equipamento equipamento, Responsavel responsavel,
                        LocalDate dataRetirada, LocalDate dataDevolucao,
                        String observacaoRetirada, String observacaoDevolucao,
                        StatusMovimentacao status) {
        this.id = id;
        this.equipamento = equipamento;
        this.responsavel = responsavel;
        this.dataRetirada = dataRetirada;
        this.dataDevolucao = dataDevolucao;
        this.observacaoRetirada = observacaoRetirada;
        this.observacaoDevolucao = observacaoDevolucao;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Equipamento getEquipamento() { return equipamento; }
    public void setEquipamento(Equipamento equipamento) { this.equipamento = equipamento; }
    public Responsavel getResponsavel() { return responsavel; }
    public void setResponsavel(Responsavel responsavel) { this.responsavel = responsavel; }
    public LocalDate getDataRetirada() { return dataRetirada; }
    public void setDataRetirada(LocalDate dataRetirada) { this.dataRetirada = dataRetirada; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public void setDataDevolucao(LocalDate dataDevolucao) { this.dataDevolucao = dataDevolucao; }
    public String getObservacaoRetirada() { return observacaoRetirada; }
    public void setObservacaoRetirada(String observacaoRetirada) { this.observacaoRetirada = observacaoRetirada; }
    public String getObservacaoDevolucao() { return observacaoDevolucao; }
    public void setObservacaoDevolucao(String observacaoDevolucao) { this.observacaoDevolucao = observacaoDevolucao; }
    public StatusMovimentacao getStatus() { return status; }
    public void setStatus(StatusMovimentacao status) { this.status = status; }
}
