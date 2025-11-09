🛒 Projeto: Cadastro de Produtos (Spring Boot)

📘 Descrição

Este projeto tem como objetivo criar um sistema de cadastro de produtos utilizando o Spring Boot e o banco de dados H2.
Ele permite cadastrar, listar, atualizar, remover e consultar o total do preço de todos os produtos cadastrados.

Além disso, o projeto utiliza conceitos modernos como DTO (Data Transfer Object) e Stream API do Java para tornar o código mais limpo e eficiente.

⚙️ Tecnologias Utilizadas

☕ Java 17+

🌱 Spring Boot 3+

🧩 Spring Web

💾 Spring Data JPA

🧠 H2 Database

📦 Maven

🧰 Postman (para testes da API)

🧱 Estrutura do Projeto

src/main/java/backend/Projeto/produto
│
├── controller   → Controla as requisições HTTP
│    └── ProdutoC.java
│
├── dto          → Objetos de transferência de dados (DTO)
│    └── ProdutoResponseDTO.java
│
├── entitie      → Classes que representam as tabelas do banco
│    └── ProdutoE.java
│
├── repository   → Comunicação direta com o banco de dados
│    └── ProdutoR.java
│
└── service      → Regras de negócio e lógica do sistema
     └── ProdutoS.java

📄 Funcionalidades

🔹 1. Cadastrar produto

POST /produtos
Exemplo de JSON:

{
  "nomeProduto": "Notebook Lenovo",
  "categoriaProduto": "Informática",
  "preco": 3200.50
}

🔹 2. Listar todos os produtos

GET /produtos

🔹 3. Buscar produto por ID

GET /produtos/{id}

🔹 4. Atualizar produto

PUT /produtos/{id}

🔹 5. Deletar produto

DELETE /produtos/{id}

🔹 6. Listar produtos + total dos preços

GET /produtos/total

💡 Conceitos Importantes Aprendidos

🧩 DTO (Data Transfer Object)

O DTO é uma classe usada para transferir dados entre as camadas da aplicação, sem expor diretamente a entidade do banco de dados.

👉 No projeto, o ProdutoResponseDTO é usado para retornar a lista de produtos junto com o valor total dos preços.

Exemplo:

public class ProdutoResponseDTO {
    private List<ProdutoE> produtos;
    private double total;

    public ProdutoResponseDTO(List<ProdutoE> produtos, double total) {
        this.produtos = produtos;
        this.total = total;
    }
}

⚙️ Stream API, mapToDouble e sum

Esses métodos permitem trabalhar com coleções de forma funcional e elegante.

Trecho usado no ProdutoService:

public double calcularTotalProdutos() {
    List<ProdutoE> produtos = repository.findAll();

    return produtos.stream()        // Cria um fluxo dos produtos
                   .mapToDouble(ProdutoE::getPreco) // Mapeia cada produto para seu preço
                   .sum();          // Soma todos os preços
}


🧠 Explicação passo a passo:

repository.findAll() → busca todos os produtos do banco.

stream() → cria um fluxo (pipeline) de dados para processar.

mapToDouble(ProdutoE::getPreco) → extrai o valor preco de cada produto.

sum() → soma todos os preços.

O resultado é o valor total dos produtos cadastrados.

🗃️ Banco de Dados

O projeto utiliza o H2 Database para testes.
No arquivo application.properties, você pode escolher entre um banco em memória ou persistente.

💾 Exemplo de configuração persistente:
spring.datasource.url=jdbc:h2:file:./data/testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
spring.jpa.show-sql=true


Acesse o console H2 em:

http://localhost:8080/h2-console

🚀 Como Executar o Projeto

Clone o repositório

git clone https://github.com/seu-usuario/projeto-produtos.git


Abra o projeto em sua IDE (Eclipse, IntelliJ, VS Code)

Execute a aplicação Spring Boot

Acesse a API:

http://localhost:8080/produtos

🧠 Resumo do Aprendizado

Conceito	       O que faz	Onde                                          foi usado
Entity	    Representa a tabela no banco	                              ProdutoE.java
Repository	Conecta o código ao banco de dados                          ProdutoR.java
Service	   Contém a lógica e regras de negócio                          ProdutoS.java
Controller	Recebe e responde às requisições HTTP                     	ProdutoC.java
DTO	       Retorna dados de forma personalizada	                        ProdutoResponseDTO.java
Stream + mapToDouble + sum	Calcula total de preços de forma funcional	ProdutoS.java

✨ Autor

Maicon — Desenvolvedor Java em formação
Projeto criado para estudos de Spring Boot, JPA e boas práticas de arquitetura.
