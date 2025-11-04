## Teste vr Software

App desenvolvido para teste tecnico pratico com RabbitMQ, Java com Spring e frontend com Flutter.

Objetivo: simular fila de notificações com update automático de status

Requisitos:

Pré-requisitos

Java 17+ (verifique com java -version)

Baixe o JDK 17 LTS da Oracle

ou use o Temurin JDK

Maven (mvn -version)

já vem junto em muitas distros Java 17. Se não tiver:
sudo apt install maven ou choco install maven

RabbitMQ (não precisa instalar localmente)
Você vai usar o RabbitMQ já hospedado no CloudAMQP:

Rodar o backend (/notificacao)
mvn spring-boot:run

Rodar o frontend (/notificação_app)
flutter run

