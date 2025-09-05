package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.entrada;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;

public interface PessoaServicePort {

    PessoaBo criarPessoa(PessoaBo pessoa);

    PessoaBo adicionarEndereco(int id, String cep);
}
