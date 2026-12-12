# Resumo: segurança de usuários

## Objetivo

Preparar o projeto para autenticar usuários com Spring Security, protegendo as páginas internas e armazenando senhas de forma segura, conforme os requisitos de login e cadastro do projeto avaliativo.

## O que foi feito e por quê

- **Spring Boot e dependências** — O `pom.xml` recebeu Spring Boot, Spring Security, Spring Data JPA, Thymeleaf e Validation. São as bibliotecas necessárias para iniciar a aplicação web, proteger rotas, persistir usuários, exibir formulários e validar os dados.
- **Inicialização da aplicação** — A classe `Main` agora inicia o Spring Boot. Isso permite que o framework configure os componentes e disponibilize as páginas web.
- **Configuração de segurança** — `SecurityConfig` define quais rotas podem ser acessadas sem login, exige autenticação nas demais, configura o formulário de login e habilita logout.
- **Senha com BCrypt** — O `PasswordEncoder` usa BCrypt para armazenar um hash da senha, em vez da senha original. O Spring Security também utiliza esse codificador para verificar a senha durante o login.
- **Entidade `Usuario`** — Representa o usuário persistido no banco, com nome, login e senha. As validações e restrições da entidade ajudam a exigir os campos e manter o login único.
- **Repositório de usuários** — `UsuarioRepository` consulta e salva usuários no MySQL, incluindo a verificação de login duplicado.
- **Serviço de usuários** — `UsuarioService` aplica a regra de cadastro, codifica a senha antes de salvar e carrega usuários para o processo de autenticação.
- **Controlador e páginas** — `UsuarioController` conecta as rotas às páginas de login e cadastro. As páginas Thymeleaf exibem os formulários e mensagens de sucesso ou erro; a página principal confirma o acesso autenticado e oferece logout.
- **Configuração do banco e SQL** — `application.properties` define a conexão MySQL e as opções JPA. O script SQL inclui a tabela `usuarios` para armazenar as contas.
- **Instruções no README** — Documenta a configuração do banco e os comandos básicos para iniciar e acessar a aplicação.

## Fluxo básico

1. A pessoa cria uma conta pela página de cadastro.
2. O sistema verifica os campos e se o login já existe.
3. A senha é codificada com BCrypt antes de ser armazenada.
4. No login, o Spring Security busca o usuário no banco e compara a senha informada com o hash.
5. Após autenticar, a pessoa acessa a página principal e pode sair usando logout.

## Observação

Esta etapa implementa a base de segurança e o cadastro/login. Os CRUDs de produtos e categorias e o controle de movimentações previstos no documento avaliativo ainda não fazem parte desta implementação. A conexão também depende de o MySQL estar instalado, com o banco configurado, e das credenciais corretas em `application.properties`.
