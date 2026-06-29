package br.com.senai.produtos.dto;

public class ResponsavelResponseDTO {

    private Long id;
    private String nome;
    private String email;
    private String setor;

    public ResponsavelResponseDTO(Long id,
                                  String nome,
                                  String email,
                                  String setor) {

        this.id = id;
        this.nome = nome;
        this.email = email;
        this.setor = setor;
    }

    public Long getId() {
        return id;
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
}