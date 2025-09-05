package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.aplicacao.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.EnderecoBo;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.entrada.PessoaServicePort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.BuscaEnderecoPort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.EnderecoCachePort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.persistencia.listabd.PessoaRepositorioPort;

@Service
public class PessoaService implements PessoaServicePort {

    private final PessoaRepositorioPort pessoaRepositorioPort;
    private final EnderecoCachePort enderecoCachePort;
    private final BuscaEnderecoPort buscaEnderecoPort;

    public PessoaService(PessoaRepositorioPort pessoaRepositorioPort,
                         EnderecoCachePort enderecoCachePort,
                         BuscaEnderecoPort buscaEnderecoPort) {
        this.pessoaRepositorioPort = pessoaRepositorioPort;
        this.enderecoCachePort = enderecoCachePort;
        this.buscaEnderecoPort = buscaEnderecoPort;
    }

    @Override
    public PessoaBo criarPessoa(PessoaBo pessoa) {
        if (pessoa == null) throw new IllegalArgumentException("Pessoa nula");
        if (pessoa.getNome() == null || pessoa.getNome().isBlank())
            throw new IllegalArgumentException("Nome obrigatório");
        return pessoaRepositorioPort.cadastrarPessoa(pessoa);
    }

    @Override
    public PessoaBo adicionarEndereco(int id, String cep) {
        PessoaBo pessoa = pessoaRepositorioPort.buscarPeloId(id);
        if (pessoa == null) throw new IllegalArgumentException("Pessoa id " + id + " não encontrada");

        String cepNorm = EnderecoBo.normalizeCep(cep);
        if (cepNorm == null || cepNorm.isBlank()) throw new IllegalArgumentException("CEP inválido");

        Optional<EnderecoBo> emCache = enderecoCachePort.buscar(cepNorm);
        EnderecoBo endereco = emCache.orElseGet(() -> {
            EnderecoBo via = buscaEnderecoPort.buscarPorCep(cepNorm);
            if (via != null) enderecoCachePort.salvar(cepNorm, via);
            return via;
        });

        if (endereco == null) throw new IllegalArgumentException("CEP não encontrado: " + cepNorm);

        pessoa.setEndereco(endereco);
        pessoaRepositorioPort.atualizarPessoa(pessoa);
        return pessoa;
    }
}
