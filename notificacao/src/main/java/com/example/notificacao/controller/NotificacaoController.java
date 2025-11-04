package com.example.notificacao.controller;

import com.example.notificacao.service.NotificacaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@RestController
@RequestMapping("/api")

public class NotificacaoController {

    private final NotificacaoService notificacaoService;

    public NotificacaoController(NotificacaoService notificacaoService) {
        this.notificacaoService = notificacaoService;
    }

@PostMapping("/enviar")
public ResponseEntity<Map<String, String>> enviarNotificacao(@RequestBody Map<String, String> payload) {
    String mensagemId = payload.get("mensagemId");
    String conteudoMensagem = payload.get("conteudoMensagem");

    notificacaoService.enviarParaFila(mensagemId, conteudoMensagem);

    return ResponseEntity.accepted().body(
        Map.of("mensagemId", mensagemId, "status", "Enviado para fila de processamento")
    );
}


  @GetMapping("/status/{mensagemId}")
public ResponseEntity<Map<String, String>> getStatus(@PathVariable String mensagemId) {
    String status = notificacaoService.getStatus(mensagemId);
    return ResponseEntity.ok(Map.of("mensagemId", mensagemId, "status", status));
}
}