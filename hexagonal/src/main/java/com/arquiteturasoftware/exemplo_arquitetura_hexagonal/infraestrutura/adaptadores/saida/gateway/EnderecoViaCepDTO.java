package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.gateway;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.EnderecoBo;
import lombok.Data;

@Data
public class EnderecoViaCepDTO {
    private String cep;
    private String logradouro;
    private String complemento;
    private String bairro;
    private String localidade;
    private String uf;

    public EnderecoBo toBo() {
        EnderecoBo bo = new EnderecoBo();
        bo.setCep(this.cep);
        bo.setLogradouro(this.logradouro);
        bo.setComplemento(this.complemento);
        bo.setBairro(this.bairro);
        bo.setCidade(this.localidade);
        bo.setUf(this.uf);
        return bo;
    }
}
