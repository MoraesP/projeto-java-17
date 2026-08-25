package com.pedidos.pedido;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;

/**
 * Configuração Spring Boot mínima só para os testes de integração deste módulo.
 * O módulo "pedido" não depende do módulo "app" (é o contrário), então
 * PedidosApplication não está no classpath aqui — @DataJpaTest/@SpringBootTest
 * precisam de uma classe @SpringBootConfiguration em algum pacote ancestral
 * do teste (com.pedidos.pedido.*) para conseguirem subir o contexto.
 */
@SpringBootConfiguration
@EnableAutoConfiguration
class TestApplication {
}
