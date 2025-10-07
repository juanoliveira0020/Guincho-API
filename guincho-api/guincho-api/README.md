# Guincho 24 Horas - API REST (Help Veículos)

API simples para registrar solicitações de guincho.

## Stack
- Spring Boot 3
- Spring Web, Spring Data JPA
- MySQL (localhost)
- Lombok
- Bean Validation

## Banco de dados
- URL: `jdbc:mysql://localhost:3306/guincho_db`
- Usuário: `root`
- Senha: `root`
- A propriedade `createDatabaseIfNotExist=true` cria o banco automaticamente.

## Como executar (IntelliJ IDEA Community)
1. Abra o IntelliJ e **Open** este diretório como projeto Maven.
2. Aguarde o download das dependências do Maven.
3. Rodar a classe `GuinchoApplication` (botão ▶️). A aplicação sobe na porta **8080**.

## Endpoints (Postman)
- `GET http://localhost:8080/api/solicitacoes` – lista todas.
- `GET http://localhost:8080/api/solicitacoes/{id}` – busca por id.
- `POST http://localhost:8080/api/solicitacoes` – cria.
- `PUT http://localhost:8080/api/solicitacoes/{id}` – atualiza.
- `DELETE http://localhost:8080/api/solicitacoes/{id}` – exclui.

### Exemplo de JSON (POST/PUT)
```json
{
  "placaVeiculo": "ABC1234",
  "nomeCliente": "Maria da Silva",
  "foneCelular": "11988887777",
  "endereco": "Rua A, 123",
  "cidade": "São Paulo"
}
```

## Dicas
- Se o Lombok marcar erros no editor, instale o plugin Lombok no IntelliJ (File > Settings > Plugins > Lombok, e habilite *Annotation Processing*).
