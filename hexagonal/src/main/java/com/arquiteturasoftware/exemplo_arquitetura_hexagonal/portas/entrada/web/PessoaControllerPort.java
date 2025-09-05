package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.entrada.web;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.dto.PessoaDto;

public interface PessoaControllerPort {

    PessoaDto cadastrarPessoa(PessoaDto pessoaDto);
}
