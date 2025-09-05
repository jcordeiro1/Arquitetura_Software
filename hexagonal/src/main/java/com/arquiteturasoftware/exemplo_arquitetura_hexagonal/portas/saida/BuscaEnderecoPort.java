package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.EnderecoBo;

public interface BuscaEnderecoPort {
    EnderecoBo buscarPorCep(String cep);
}
