package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.gateway;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "viacep", url = "${client.viacep.base-url:https://viacep.com.br/ws}")
public interface ViaCepClient {
    @GetMapping("/{cep}/json")
    EnderecoViaCepDTO buscar(@PathVariable("cep") String cep);
}
