package com.arquiteturasoftware.exemplo_arquitetura_hexagonal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = {
    "com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.gateway"
})
public class ExemploArquiteturaHexagonalApplication {
    public static void main(String[] args) {
        SpringApplication.run(ExemploArquiteturaHexagonalApplication.class, args);
    }
}
