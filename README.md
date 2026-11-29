# Baozi Store
API REST de clientes, produtos e pedidos. Requer JDK 17 e Maven 3.6.3 ou superior.

## Executar
Na pasta do arquivo pom.xml, execute `mvn spring-boot:run`. No primeiro uso, o Maven baixa as dependências. A API fica disponível em `http://localhost:8080`, na porta 8080 padrão do Spring Boot. O banco H2 cria o arquivo `dados/baozi.mv.db` e mantém os registros entre execuções.

## Testar no Postman
Importe `Baozi.postman_collection.json` no Postman Desktop. Com a API ligada, envie as 13 requisições na ordem da coleção. Os IDs retornados nos cadastros são usados nas consultas e exclusões. A tentativa de excluir o produto enquanto o pedido existe retorna 409. Depois, a coleção remove primeiro o pedido, em seguida o produto e por último o cliente. As exclusões concluídas retornam 204 e, por isso, não trazem corpo de resposta.

Os endpoints POST e GET de listagem usam `/clientes`, `/produtos` e `/pedidos`. Para consultar ou excluir um registro, acrescente `/{id}`. O cadastro de pedido recebe `clienteId`, `produtoId` e `quantidade`. A resposta inclui o cliente e o produto associados.
