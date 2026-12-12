# projeto_java_controlePatrimonio
Projeto desenvolvido no objetivo de ser avaliado pelo professor da instituição SENAI, se consiste em sistema de controle patrimonial.

## Executar com Spring Boot

1. Crie o banco `laboratorio_db` no MySQL e execute o script `criacao_banco_relacional_projeto.sql`.
2. Configure usuário e senha do MySQL em `controle_equipamentos/src/main/resources/application.properties`.
3. Na pasta `controle_equipamentos`, execute `mvn spring-boot:run`.
4. Acesse `http://localhost:8080/login`.

As senhas dos usuários são armazenadas com BCrypt. Primeiro cadastre um usuário pela página `/cadastro`; depois use o login e a senha cadastrados.
