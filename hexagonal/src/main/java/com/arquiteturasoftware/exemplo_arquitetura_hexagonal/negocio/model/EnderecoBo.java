package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model;

import lombok.Data;

@Data
public class EnderecoBo {
    private String cep;
    private String logradouro;
    private String complemento;
    private String bairro;
    private String cidade; // domínio usa 'cidade'
    private String uf;

    public static String normalizeCep(String cep) {
        // remove tudo que não for dígito
        return cep == null ? null : cep.replaceAll("\\D", "");
    }

    // Ponte para 'localidade' (ViaCEP)
    public String getLocalidade() { return getCidade(); }
    public void setLocalidade(String localidade) { setCidade(localidade); }
}
