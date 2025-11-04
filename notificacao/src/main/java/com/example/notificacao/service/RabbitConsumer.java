package com.example.notificacao.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component

public class RabbitConsumer { 

    private final RabbitTemplate rabbitTemplate;
    private final NotificacaoService notificacaoService;

    public RabbitConsumer(RabbitTemplate rabbitTemplate, NotificacaoService notificacaoService) {
        this.rabbitTemplate = rabbitTemplate;
        this.notificacaoService = notificacaoService;
    }

    @RabbitListener(queues = "fila.notificacao.entrada.raphael")
    public void consumirMensagem(Map<String , String> mensagem) throws InterruptedException {
        String mensagemId = mensagem.get("mensagemId");
        String conteudoMensagem = mensagem.get("conteudoMensagem");

        // Simula o processamento da mensagem
        Thread.sleep(2000); 

        // Atualiza o status da mensagem para "Processado"
        String status = "processado_sucesso";
        notificacaoService.updateStatus(mensagemId, status);

       
        rabbitTemplate.convertAndSend("fila.notificacao.status.raphael", Map.of(
            "mensagemId", mensagemId,
            "status", status
        ));
     
    }
}
