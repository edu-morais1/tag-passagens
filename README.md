# tag-passagens

Cobrança de passagens de tag em pedágio e estacionamento, com saldo pré-pago, extrato e contestação.

Em construção.

## Como rodar

Você precisa de Java 21 e Docker.

```bash
docker compose up -d --wait
./mvnw -pl cobranca spring-boot:run
```

O serviço responde em `http://localhost:8080/actuator/health`. O MySQL usa a porta 3307.

## Testes

```bash
./mvnw test     # rápidos, sem banco
./mvnw verify   # todos, com um MySQL real criado pelo Testcontainers
```
