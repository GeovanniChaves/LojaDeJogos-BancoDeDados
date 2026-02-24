READ.me

🎮 Sistema Loja de Games

Aplicação backend desenvolvida em Java com Spring Boot integrada ao MySQL, permitindo cadastro e listagem de jogos via terminal.

O projeto demonstra conhecimentos em:

Arquitetura em camadas

Persistência de dados com JPA

Integração com banco relacional

Organização de projeto Spring Boot

Execução sem interface gráfica (modo console)


📌 Objetivo

Praticar conceitos fundamentais de desenvolvimento backend utilizando:

Spring Boot

Spring Data JPA

Hibernate

MySQL

Injeção de dependência

Mapeamento objeto-relacional (ORM)


🛠 Tecnologias

Java 17+

Spring Boot

Spring Data JPA

Hibernate

MySQL

Maven


🗂 Estrutura do Projeto
com.game.sistema
├── controller
├── model
├── repository
├── service
└── SistemaApplication

O projeto segue o padrão de separação por camadas:

Model → Representação da entidade

Repository → Acesso ao banco de dados

Service → Regras de negócio

Controller → Camada de exposição (API REST)

Application → Inicialização da aplicação


🗄 Banco de Dados

Banco utilizado: MySQL

CREATE DATABASE lojagames;


Configuração principal:

spring.datasource.url=jdbc:mysql://localhost:3306/lojagames
spring.datasource.username=Seu_Usuario
spring.datasource.password=Sua_Senha
spring.jpa.hibernate.ddl-auto=update


🚀 Funcionalidades

Cadastro de jogos

Listagem de jogos

Persistência automática no banco de dados

Execução via terminal com CommandLineRunner


▶ Como Executar

Iniciar o MySQL.

Criar o banco lojagames.

Configurar usuário e senha no application.properties.

Executar como Spring Boot App no Eclipse.


👨‍💻 Autor

Geovanni Chaves
Estudante de Java com foco em desenvolvimento backend.
