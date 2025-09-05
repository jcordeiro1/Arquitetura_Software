package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.persistencia.listabd;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;

public interface PessoaRepositorioPort {

    PessoaBo cadastrarPessoa(PessoaBo pessoa);

    PessoaBo buscarPeloNome(String nome);

    PessoaBo buscarPeloCpf(String cpf);

    PessoaBo buscarPeloId(int id);

    void atualizarPessoa(PessoaBo pessoa);
}
