# Baozi Store - API REST

Projeto da atividade prática de Desenvolvimento Web Back-End: Java 17, Spring Boot 3.4.4, Spring Data JPA, H2 e API REST no padrão MVC.

## Requisitos
- JDK 17 ou superior
- Maven 3.9 ou superior

## Executar
Na pasta do projeto:

```bash
mvn spring-boot:run
```

A API ficará em `http://localhost:8080`. O banco H2 é em memória: os dados são reiniciados quando a aplicação é encerrada. Console H2: `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:baozistore`, usuário `sa`, senha em branco).

## Estrutura
- `model`: entidades JPA Cliente, Produto e Pedido.
- `repository`: interfaces Spring Data JPA para persistência.
- `service`: regras de validação das referências do Pedido.
- `controller`: endpoints REST.
- `exception`: respostas padronizadas para erros 404 e 400.

## Endpoints
Para cada recurso (`/api/clientes`, `/api/produtos`, `/api/pedidos`):
- `POST /api/...` cria (201)
- `GET /api/...` lista (200)
- `GET /api/.../{id}` consulta (200 ou 404)
- `PUT /api/.../{id}` atualiza (200 ou 404)
- `DELETE /api/.../{id}` exclui (204 ou 404)

Pedido recebe `clienteId`, `produtoId` e `quantidade`. A API verifica se cliente e produto existem e se a quantidade é positiva.

## Testes Postman
Importe `postman/Baozi-Store-API.postman_collection.json`. Inicie a aplicação e execute na ordem: POST Cliente, POST Produto, POST Pedido; em seguida GET geral e GET por ID. Para demonstrar DELETE, execute por último. Os IDs são armazenados automaticamente na coleção após os POST.

## Dados de exemplo
Cliente: `NomeRU` (substituir pelo nome seguido do RU do aluno); produto: Pãozinho chinês Baozi, preço R$ 8,50, estoque disponível; pedido: 3 unidades.

No Windows, também é possível executar `iniciar-api.bat` após instalar o Maven e configurar o PATH. Se usar IntelliJ IDEA, abra a pasta como projeto Maven e execute a classe `BaoziStoreApiApplication`.
