package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.cache.redis;

public interface CachePort {

    void salvar(String chave, String valor, long ttl);

    String buscar(String chave);


}
