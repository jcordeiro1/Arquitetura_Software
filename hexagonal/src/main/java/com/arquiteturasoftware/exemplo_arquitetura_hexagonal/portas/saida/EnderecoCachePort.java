package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida;

import java.util.Optional;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.EnderecoBo;

public interface EnderecoCachePort {
    Optional<EnderecoBo> buscar(String cep);
    void salvar(String cep, EnderecoBo endereco);
}
