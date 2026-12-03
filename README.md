# 🛒 Sistema de Gerenciamento de Produtos

Projeto desenvolvido em **Java** com **JDBC** e **MariaDB**, com o objetivo de praticar operações com banco de dados, organização em camadas e aplicação de regras de negócio.

## 🚀 Tecnologias utilizadas

- Java 21
- JDBC
- MariaDB
- Maven
- IntelliJ IDEA

## 📌 Funcionalidades

- Cadastro de produtos.
- Listagem de produtos.
- Busca de produtos por ID.
- Atualização de nome, preço e estoque.
- Atualização e remoção de categoria.
- Exclusão de produtos.
- Relacionamento entre produtos e categorias.
- Listagem utilizando `LEFT JOIN`.
- Validação de dados antes das operações.
- Controle de transações com `commit` e `rollback`.

## 🏗️ Estrutura do projeto

O projeto foi organizado em camadas para separar as responsabilidades:

- **Main:** interação com o usuário por meio do menu no terminal.
- **Service:** regras de negócio e validações.
- **Repository:** comunicação com o banco de dados utilizando JDBC.
- **Model:** classes que representam os objetos do sistema.
- **Database:** configuração e conexão com o banco de dados.

## 🗄️ Banco de dados

O projeto utiliza MariaDB e possui duas tabelas principais:

**Produto**
- id
- nome
- preco
- estoque
- categoria_id

**Categoria**
- id
- nome

O relacionamento permite que um produto tenha uma categoria ou permaneça sem categoria.

## ⚙️ Como executar

1. Instale o JDK 21.
2. Instale o MariaDB ou utilize o XAMPP.
3. Crie o banco de dados chamado `loja`.
4. Configure as tabelas `produto` e `categoria`.
5. Confira as credenciais de conexão no arquivo `ConnectionFactory`.
6. Abra o projeto na sua IDE.
7. Execute a classe `Main`.

## 📚 Objetivo do projeto

Este projeto foi desenvolvido como parte dos meus estudos em Java, com foco em consolidar conhecimentos de JDBC, SQL, operações CRUD, relacionamentos entre tabelas, tratamento de exceções e organização de código.

---

**Desenvolvido por Bryan Gabriel**