# 🚌 Cartão de Transporte (Spring Boot)

Projeto de estudo. Estou aprendendo **Spring Boot** e usei um sistema simples de cartão de transporte para praticar.

## O que estou estudando aqui

- **Spring Boot**: criação e configuração do projeto
- **Spring Web MVC**: controllers, rotas e formulários
- **Thymeleaf**: telas em HTML que mostram dados do Java
- **Spring Data JPA / Hibernate**: salvar e buscar dados sem escrever SQL
- **Banco de dados H2**
- **Validação de formulários** com Bean Validation
- **Organização em camadas**: entidade, repositório, serviço e controller
- **Testes automatizados** com JUnit e MockMvc

## O que o sistema faz

- Cadastrar cartões (número e nome do passageiro)
- Recarregar o saldo
- Passar na catraca (desconta a tarifa de R$ 4,50)
- Bloquear a passagem quando o saldo é insuficiente

## Como rodar

Precisa ter o **Java 21** instalado.

```
.\mvnw spring-boot:run
```

Depois acesse **http://localhost:8080** no navegador.
