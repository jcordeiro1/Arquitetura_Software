package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.aplicacao.services;

import org.springframework.stereotype.Service;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.ValidaCpfPort;

@Service
public class ConsultaCpfService {

    private final ValidaCpfPort validaCpfPort;

    public ConsultaCpfService(ValidaCpfPort validaCpfPort) {
        this.validaCpfPort = validaCpfPort;
    }

    public boolean validarCpf(String cpf) {
        // delega para a porta (stub retorna true em dev)
        return validaCpfPort.validar(cpf);
    }
}
