package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.cache.redis;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.cache.redis.CachePort;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class CacheAdapter implements CachePort {

    private final StringRedisTemplate redisTemplate;

    public CacheAdapter(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public void salvar(String chave, String valor, long ttl) {
        redisTemplate
                .opsForValue()
                .set(chave, valor, ttl, TimeUnit.MINUTES);
    }

    @Override
    public String buscar(String chave) {
        return redisTemplate
                .opsForValue()
                .get(chave);
    }

}

