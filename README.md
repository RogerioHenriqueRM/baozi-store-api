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

A API ficará disponível em `http://localhost:8080`. O banco H2 está configurado em memória; os dados são reiniciados quando a aplicação é encerrada. Console H2: `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:baozistore`, usuário `sa`, senha em branco).

## Estrutura
- `model`: entidades JPA Cliente, Produto e Pedido.
- `repository`: interfaces Spring Data JPA para persistência.
- `service`: regras de validação das referências do Pedido.
- `controller`: endpoints REST.
- `exception`: tratamento de erros da API.

## Endpoints
Para cada recurso (`/api/clientes`, `/api/produtos`, `/api/pedidos`):
- `POST /api/...` cria (201)
- `GET /api/...` lista (200)
- `GET /api/.../{id}` consulta por ID
- `PUT /api/.../{id}` atualiza
- `DELETE /api/.../{id}` exclui (204)

O pedido recebe `clienteId`, `produtoId` e `quantidade`. A API valida a existência do cliente e do produto e exige quantidade positiva. A exclusão de cliente ou produto associado a pedido é bloqueada com HTTP 409 Conflict.

## Requisições Postman
As requisições estão versionadas em formato YAML do workspace Postman na pasta `postman/Baozi Store API`, separadas por Clientes, Produtos e Pedidos. Abra/sincronize essa pasta como workspace Git no Postman. Os arquivos são definições nativas de requisição YAML; não são uma coleção JSON exportada.

Ordem sugerida dos testes: POST Cliente, POST Produto, POST Pedido; depois GET geral e GET por ID. Para demonstrar a integridade referencial, tente excluir Cliente e Produto enquanto o Pedido existir (HTTP 409); exclua o Pedido e repita as exclusões (HTTP 204).

## Dados de exemplo
Cliente: nome completo do aluno seguido do RU; produto: Baozi Tradicional, preço R$ 8,50, estoque disponível; pedido: 5 unidades.

No Windows, também é possível executar `iniciar-api.bat` após instalar o Maven e configurar o PATH. No IntelliJ IDEA, abra a pasta como projeto Maven e execute a classe `BaoziStoreApiApplication`.
