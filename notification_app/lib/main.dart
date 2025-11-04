import 'dart:async';
import 'dart:convert';
import 'package:flutter/material.dart';
import 'package:http/http.dart' as http;
import 'package:uuid/uuid.dart';

void main() => runApp(const NotificacaoApp());

class NotificacaoApp extends StatelessWidget {
  const NotificacaoApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      home: NotificacaoPage(),
    );
  }
}

class NotificacaoPage extends StatefulWidget {
  @override
  State<NotificacaoPage> createState() => _NotificacaoPageState();
}

class _NotificacaoPageState extends State<NotificacaoPage> {
  final _controller = TextEditingController();
  final _uuid = Uuid();
  final List<Map<String, String>> _mensagens = [];

  Future<void> _enviarNotificacao() async {
    final id = _uuid.v4();
    final conteudo = _controller.text;
    if (conteudo.isEmpty) return;

    setState(() {
      _mensagens.add({'id': id, 'conteudo': conteudo, 'status': 'Aguardando'});
    });

    await http.post(
      Uri.parse('http://localhost:8080/api/enviar'),
      headers: {'Content-Type': 'application/json'},
      body: jsonEncode({'mensagemId': id, 'conteudoMensagem': conteudo}),
    );

    _controller.clear();
  }

  Future<void> _atualizarStatus() async {
    for (var msg in _mensagens) {
      final resp = await http.get(Uri.parse(
          'http://localhost:8080/api/status/${msg['id']}'));
      final data = jsonDecode(resp.body);
      setState(() => msg['status'] = data['status']);
    }
  }

  @override
  void initState() {
    super.initState();
    Timer.periodic(const Duration(seconds: 4), (_) => _atualizarStatus());
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Envio de Notificações')),
      body: Padding(
        padding: const EdgeInsets.all(16.0),
        child: Column(children: [
          TextField(
            controller: _controller,
            decoration: const InputDecoration(labelText: 'Conteúdo da mensagem'),
          ),
          const SizedBox(height: 8),
          ElevatedButton(
              onPressed: _enviarNotificacao,
              child: const Text('Enviar Notificação')),
          const Divider(),
          Expanded(
            child: ListView.builder(
              itemCount: _mensagens.length,
              itemBuilder: (context, index) {
                final msg = _mensagens[index];
                return ListTile(
                  title: Text(msg['conteudo']!),
                  subtitle: Text('ID: ${msg['id']}\nStatus: ${msg['status']}'),
                );
              },
            ),          ),
        ]),
      ),
    );
  }
}
