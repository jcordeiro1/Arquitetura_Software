package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.persistencia.listabd.mapper;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.persistencia.listabd.dao.PessoaDao;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;

public class PessoaMapper {

    private PessoaMapper() {}

    public static PessoaBo toBo(PessoaDao pessoaDao) {
        final PessoaBo pessoaCadastradaBo = new PessoaBo();

        pessoaCadastradaBo.setId(pessoaDao.getId());
        pessoaCadastradaBo.setNome(pessoaDao.getNome());
        pessoaCadastradaBo.setIdade(pessoaDao.getIdade());
        pessoaCadastradaBo.setAltura(pessoaDao.getAltura());
        pessoaCadastradaBo.setGenero(pessoaDao.getGenero());
        pessoaCadastradaBo.setCpf(pessoaDao.getCpf());
        pessoaCadastradaBo.setSituacaoCpf(pessoaDao.getSituacaoCpf());
        return pessoaCadastradaBo;
    }

    public static PessoaDao toDao(PessoaBo pessoaBo) {
        final PessoaDao pessoaDao = new PessoaDao();

        pessoaDao.setNome(pessoaBo.getNome());
        pessoaDao.setAltura(pessoaBo.getAltura());
        pessoaDao.setCpf(pessoaBo.getCpf());
        pessoaDao.setGenero(pessoaBo.getGenero());
        pessoaDao.setIdade(pessoaBo.getIdade());
        pessoaDao.setSituacaoCpf(pessoaBo.getSituacaoCpf());
        return pessoaDao;
    }
}
