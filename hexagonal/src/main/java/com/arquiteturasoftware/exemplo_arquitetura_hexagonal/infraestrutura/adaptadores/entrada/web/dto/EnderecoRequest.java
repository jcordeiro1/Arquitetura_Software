package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.dto;

public class EnderecoRequest {
    private String cep;

    public EnderecoRequest() {}

    public EnderecoRequest(String cep) { this.cep = cep; }

    public String getCep() { return cep; }
    public void setCep(String cep) { this.cep = cep; }
}
