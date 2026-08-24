package com.pedidos.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Ponto de entrada único do monólito modular.
 *
 * scanBasePackages/EntityScan/EnableJpaRepositories apontam para "com.pedidos"
 * (a raiz de todos os módulos) porque esta classe vive em com.pedidos.app, e o
 * component scan do Spring por padrão só olha o próprio pacote e subpacotes.
 * Sem isso, controllers/repositórios de catalogo, pedido, estoque e pagamento
 * (que vivem em com.pedidos.<contexto>.*) nunca seriam encontrados.
 */
@SpringBootApplication(scanBasePackages = "com.pedidos")
@EntityScan("com.pedidos")
@EnableJpaRepositories("com.pedidos")
public class PedidosApplication {

    public static void main(String[] args) {
        SpringApplication.run(PedidosApplication.class, args);
    }
}
