package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.dto;

public class PessoaDto {
    public int id;
    public String nome;
    public int idade;
    public float altura;
    public String genero;
    public String cpf;
    public String situacaoCpf;

    public EnderecoDto endereco;

    public static class EnderecoDto {
        public String cep;
        public String logradouro;
        public String complemento;
        public String bairro;
        public String cidade;
        public String uf;
    }
}
