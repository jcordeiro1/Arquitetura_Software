package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model;

import lombok.Data;

@Data
public class PessoaBo {
    private int id;
    private String nome;
    private int idade;
    private float altura;
    private String genero;
    private String cpf;
    private String situacaoCpf;
    private EnderecoBo endereco;

    public void validate() {
        // validações de domínio (exemplo)
    }
}
