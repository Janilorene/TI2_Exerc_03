# CRUD de Usuários 👤

Este atividade é uma aplicação **Java Web** simples que implementa um CRUD (Create, Read, Update, Delete) de usuários, utilizando:

- [Spark Framework](http://sparkjava.com/) ⚡ (micro framework web para Java)  
- [FreeMarker](https://freemarker.apache.org/) 🖼️ (template engine para HTML)  
- [PostgreSQL](https://www.postgresql.org/) 🐘 (banco de dados relacional)  
- JDBC para conexão com o banco  

---

## 🎯 Funcionalidades

- ✅ Listar todos os usuários cadastrados  
- ✅ Criar um novo usuário  
- ✅ Editar informações de um usuário  
- ✅ Excluir um usuário  
- ✅ Validação de e-mail único no banco de dados  

---

## 📂 Estrutura do Projeto
```crud-usuario/
│── src/main/java/
│ ├── app/Aplicacao.java # Classe principal (rotas do Spark)
│ ├── dao/DAO.java # Classe base para conexão
│ ├── dao/UsuarioDAO.java # Operações no banco (CRUD)
│ ├── model/Usuario.java # Modelo de dados
│ └── service/UsuarioService.java # Regras de negócio
│
│── src/main/resources/freemarker/
│ ├── list.ftl # Tela de listagem de usuários
│ └── form.ftl # Formulário de cadastro/edição
│
└── pom.xml # Gerenciamento do Maven
