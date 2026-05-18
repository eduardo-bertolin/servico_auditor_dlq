# Serviço Auditor de DLQ

Este projeto foi desenvolvido como um desafio para consumir e auditar mensagens da Dead Letter Queue (DLQ).
Sua responsabilidade principal é atuar como um *consumer*, receber mensagens de erros, classificar a severidade baseada em uma regra de negócio, e salvá-las em um banco de dados H2.

## Justificativa Arquitetural

Para o desenvolvimento deste serviço, optou-se pela **Arquitetura Hexagonal (Ports and Adapters)**.

Embora o serviço pareça simples e pudesse ser implementado usando uma *Layered Architecture* (Arquitetura em Camadas) tradicional com apenas um Controller/Listener chamando um Service que salva via Repository, a escolha pela Arquitetura Hexagonal se justifica pelos seguintes motivos:

1. **Isolamento da Regra de Negócio (Domínio):** 
   O requisito estipula uma regra de negócio muito clara: classificar a severidade (HIGH, MEDIUM, LOW) com base na quantidade de itens do pedido. Em uma arquitetura hexagonal, o pacote `domain` (onde residem o `AuditMessage` e o `Severity`) fica no centro da aplicação, completamente ignorante da existência de AWS SQS, Spring Boot ou Banco de Dados. Isso permite que a lógica de "triagem" seja puramente código Java limpo e facilmente testável.

2. **Independência de Tecnologia (Adapters):** 
   Hoje estamos usando SQS para receber as mensagens e H2 para persistir. Amanhã, o sistema pode evoluir para consumir mensagens do Kafka e salvar em um banco de dados NoSQL como MongoDB ou DynamoDB. O uso de *Ports* (`AuditDlqUseCase` e `AuditMessageRepository`) e *Adapters* (como o `SqsDlqListener` e o `AuditMessageDatabaseAdapter`) nos garante que as implementações tecnológicas externas (frameworks) possam ser trocadas ou atualizadas sem causar nenhum impacto no `application` e no `domain`.

3. **Clareza de Fluxo (Inbound e Outbound):**
   A arquitetura deixa óbvio como a informação entra (Primary/Driving Adapters) e como sai (Secondary/Driven Adapters). O fluxo `SQS -> Port In -> Service -> Port Out -> Database` é previsível, e a separação impede que anotações do JPA (`@Entity`) e anotações do SQS (`@SqsListener`) se misturem na mesma classe ou interfiram no núcleo da aplicação.

4. **Coerência Técnica:** 
   Mantém a mesma linguagem de design arquitetural adotada em todo o ecossistema dos exercícios anteriores, facilitando o entendimento de outros desenvolvedores da equipe.

## Como Executar
1. Certifique-se de que a AWS Credentials ou o ElasticMQ local (do projeto anterior) esteja rodando, para permitir a conexão do Spring Cloud AWS.
2. O banco H2 rodará em memória e estará disponível em `http://localhost:8081/h2-console`
3. A aplicação escuta na fila especificada no `application.properties` (ex: `T02N_EDUARDO_BERTOLIN_DLQ.fifo`)
