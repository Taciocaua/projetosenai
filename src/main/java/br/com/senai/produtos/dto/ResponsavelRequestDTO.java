package br.com.senai.produtos.dto;

public class ResponsavelRequestDTO {

    private String nome;
    private String email;
    private String setor;

    public ResponsavelRequestDTO() {
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getSetor() {
        return setor;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }
}