package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.gateway;

import org.springframework.stereotype.Component;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.EnderecoBo;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.BuscaEnderecoPort;

@Component
public class BuscaEnderecoAdapter implements BuscaEnderecoPort {

    private final ViaCepClient viaCepClient;

    public BuscaEnderecoAdapter(ViaCepClient viaCepClient) {
        this.viaCepClient = viaCepClient;
    }

    @Override
    public EnderecoBo buscarPorCep(String cep) {
        String normalizado = EnderecoBo.normalizeCep(cep);
        EnderecoViaCepDTO dto = viaCepClient.buscar(normalizado);
        if (dto == null) return null;
        return dto.toBo();
    }
}
