package com.example.notificacao.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


@Service

public class NotificacaoService {

    private final RabbitTemplate rabbitTemplate;
    private final Map<String, String> statusMensagens = new ConcurrentHashMap<>();

    public NotificacaoService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void enviarParaFila(String mensagemId, String conteudoMensagem) {
        Map<String, String> mensagem = Map.of(
            "mensagemId", mensagemId,
            "conteudoMensagem", conteudoMensagem
        );
        rabbitTemplate.convertAndSend("fila.notificacao.entrada.raphael", mensagem);
        statusMensagens.put(mensagemId, "Aguardando Processamento");
        
    }

    public void updateStatus(String mensagemId, String status) {
        statusMensagens.put(mensagemId, status);
    }

    public String getStatus(String mensagemId) {
        return statusMensagens.getOrDefault(mensagemId, "Aguardando");
    }
}