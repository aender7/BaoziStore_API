# Baozi Store — API REST
API acadêmica para cadastro de clientes, produtos e pedidos.

## Tecnologias
Java 17, Spring Boot 3.4.5, Spring Web, Spring Data JPA, Hibernate, H2 e Maven.

## Executar
1. Instale JDK 17 e Maven.
2. Abra esta pasta no IntelliJ IDEA, Eclipse ou VS Code.
3. Na raiz, execute `mvn spring-boot:run`.
4. A API estará em `http://localhost:8080`.

Banco H2 persistido em `./data/baozi_db`. Console: `http://localhost:8080/h2-console`.
JDBC URL: `jdbc:h2:file:./data/baozi_db` | usuário `sa` | senha vazia.

## Rotas CRUD
- `/api/clientes`
- `/api/produtos`
- `/api/pedidos`
Cada recurso possui POST, GET geral, GET por ID, PUT por ID e DELETE por ID.

## JSONs de exemplo
Cliente: `{"nome":"Aender Fonseca","clienteDesde":"2026-11-30"}`
Produto: `{"nome":"Baozi Tradicional","preco":8.50,"estoque":true}`
Pedido: `{"clienteId":1,"produtoId":1,"quantidade":3}`

Importe a coleção `postman/BaoziStore.postman_collection.json`. Execute os POSTs antes dos GETs e DELETEs. Os IDs são salvos automaticamente em variáveis da coleção.

Os prints da atividade devem ser capturados após execução real da API e das requisições no Postman. Não há evidências simuladas neste pacote.
