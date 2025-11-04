package com.example.notificacao.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class RabbitConfig { 

    @Bean
    public Queue filaEntrada() {
        return new Queue("fila.notificacao.entrada.raphael", true);
    }

    @Bean
    public Queue filaStatus(){
        return new Queue("fila.notificacao.status.raphael", true);
     }


}