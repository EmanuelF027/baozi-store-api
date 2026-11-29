# Baozi Store
API REST de clientes, produtos e pedidos. Requer JDK 17 e Maven 3.6.3 ou superior.

## Executar
Na pasta que contém o pom.xml, execute `mvn spring-boot:run`. No primeiro uso, o Maven baixa as dependências. O serviço atende em http://localhost:8080. O H2 cria o banco na pasta dados e mantém os registros entre execuções.

## Testar no Postman
Importe Baozi.postman_collection.json no Postman Desktop. Com a API ligada, envie as 12 requisições na ordem apresentada. A coleção guarda os IDs retornados e os reutiliza nas consultas e exclusões. Capture cada tela com método, URL, status e resposta. Nas criações, mostre também o corpo enviado. O DELETE retorna 204 com corpo vazio. Exclua o pedido antes do produto e do cliente.

Os endpoints POST e GET de listagem usam /clientes, /produtos e /pedidos. Para consultar ou excluir um registro, acrescente /{id}. O cadastro de pedido recebe clienteId, produtoId e quantidade. A resposta contém os objetos cliente e produto associados.
