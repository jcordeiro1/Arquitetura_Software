package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.mappers;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.dto.PessoaDto;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.EnderecoBo;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;

public class PessoaDtoMapper {

    public static PessoaBo toBo(PessoaDto dto) {
        if (dto == null) return null;
        PessoaBo pessoaBo = new PessoaBo();
        pessoaBo.setId(dto.id);
        pessoaBo.setNome(dto.nome);
        pessoaBo.setIdade(dto.idade);
        pessoaBo.setAltura(dto.altura);
        pessoaBo.setGenero(dto.genero);
        pessoaBo.setCpf(dto.cpf);
        pessoaBo.setSituacaoCpf(dto.situacaoCpf);
        if (dto.endereco != null) {
            EnderecoBo e = new EnderecoBo();
            e.setCep(dto.endereco.cep);
            e.setLogradouro(dto.endereco.logradouro);
            e.setComplemento(dto.endereco.complemento);
            e.setBairro(dto.endereco.bairro);
            e.setCidade(dto.endereco.cidade);
            e.setUf(dto.endereco.uf);
            pessoaBo.setEndereco(e);
        }
        return pessoaBo;
    }

    public static PessoaDto toDto(PessoaBo pessoaBo) {
        if (pessoaBo == null) return null;
        PessoaDto dto = new PessoaDto();
        dto.id = pessoaBo.getId();
        dto.nome = pessoaBo.getNome();
        dto.idade = pessoaBo.getIdade();
        dto.altura = pessoaBo.getAltura();
        dto.genero = pessoaBo.getGenero();
        dto.cpf = pessoaBo.getCpf();
        dto.situacaoCpf = pessoaBo.getSituacaoCpf();
        if (pessoaBo.getEndereco() != null) {
            var e = new PessoaDto.EnderecoDto();
            e.cep = pessoaBo.getEndereco().getCep();
            e.logradouro = pessoaBo.getEndereco().getLogradouro();
            e.complemento = pessoaBo.getEndereco().getComplemento();
            e.bairro = pessoaBo.getEndereco().getBairro();
            e.cidade = pessoaBo.getEndereco().getCidade();
            e.uf = pessoaBo.getEndereco().getUf();
            dto.endereco = e;
        }
        return dto;
    }
}
