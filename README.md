# Serviço de e-mail

Microsserviço em Java e Spring Boot que recebe um pedido por HTTP e envia o e-mail pela AWS SES.

Ele trabalha junto com o [serviço de eventos](https://github.com/anibaljuniorpg/microservice-java): quando alguém se inscreve em um evento, aquele serviço chama este, que envia a confirmação.

## Tecnologias

- Java 25
- Spring Boot 4
- AWS SES
- Maven

## Como rodar

Defina as variáveis de ambiente:

| Variável | Para que serve |
|---|---|
| `AWS_ACCESS_KEY_ID` | Chave de acesso da AWS |
| `AWS_SECRET_ACCESS_KEY` | Chave secreta da AWS |
| `AWS_REGION` | Região do SES (padrão: `us-east-1`) |
| `EMAIL_FROM` | Remetente verificado no SES |

Depois inicie o serviço, que responde na porta 8090:

```bash
./mvnw spring-boot:run
```

## Endpoint

`POST /api/email/send`

```json
{
  "email": "pessoa@example.com",
  "subject": "Confirmação de Inscrição",
  "body": "Você foi inscrito no evento com sucesso!"
}
```

## Organização

- `core`: o caso de uso e os dados do e-mail
- `application`: a regra que recebe o pedido e chama o envio
- `adapters`: o contrato de envio, sem depender da AWS
- `infra`: a implementação com a AWS SES
- `controllers`: a entrada HTTP

## Testes

```bash
./mvnw test
```
