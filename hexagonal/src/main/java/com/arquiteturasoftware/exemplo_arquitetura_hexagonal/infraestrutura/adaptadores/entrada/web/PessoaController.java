package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.dto.EnderecoRequest;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.dto.PessoaDto;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.mappers.PessoaDtoMapper;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.entrada.PessoaServicePort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    private final PessoaServicePort pessoaServicePort;

    public PessoaController(PessoaServicePort pessoaServicePort) {
        this.pessoaServicePort = pessoaServicePort;
    }

    @PostMapping
    public ResponseEntity<PessoaDto> criarPessoa(@RequestBody PessoaDto pessoaDto) {
        var pessoaBo = PessoaDtoMapper.toBo(pessoaDto);
        var pessoaSalva = pessoaServicePort.criarPessoa(pessoaBo);
        return ResponseEntity.status(HttpStatus.CREATED).body(PessoaDtoMapper.toDto(pessoaSalva));
    }

    @PostMapping("/{id}/endereco")
    public ResponseEntity<PessoaDto> adicionarEndereco(
            @PathVariable int id,
            @RequestBody EnderecoRequest enderecoRequest) {
        var pessoaAtualizada = pessoaServicePort.adicionarEndereco(id, enderecoRequest.getCep());
        return ResponseEntity.ok(PessoaDtoMapper.toDto(pessoaAtualizada));
    }
}
