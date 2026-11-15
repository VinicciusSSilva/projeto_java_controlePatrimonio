# Sistema de Controle Patrimonial

> Aplicação desktop em Java para gestão, rastreabilidade e manutenção de ativos físicos, estruturada sob o padrão arquitetural MVC e princípios de Orientação a Objetos.

## Escopo do Projeto

O **Controle Patrimonial** é um software desenvolvido para gerenciar o ciclo de vida de equipamentos alocados em laboratórios. O sistema resolve o problema da rastreabilidade de ativos, garantindo que as equipes saibam exatamente onde um equipamento está, qual o seu status atual (Disponível, Em uso ou Em manutenção) e suas especificações técnicas. 

Através da aplicação do pilar de **Herança** da Orientação a Objetos, o domínio foi modelado para suportar categorias especializadas de equipamentos (como Computadores e Projetores), permitindo escalabilidade para novos tipos de hardware no futuro.

*Nota Institucional: Este projeto foi concebido e implementado como requisito de avaliação técnica e acadêmica para a instituição SENAI, demonstrando a aplicação prática de Engenharia de Software.*

## Funcionalidades

O sistema implementa o acrônimo **CRUD** (Create, Read, Update, Delete) de forma completa, com validações de regra de negócio:

- **Cadastro Especializado (Create):** Inserção de equipamentos com atributos dinâmicos baseados no tipo do ativo (RAM para Computadores, Luminosidade para Projetores).
- **Busca e Listagem (Read):** Consulta individual por número de Patrimônio ou listagem geral de todos os ativos persistidos.
- **Filtro de Localização:** Módulo de busca parametrizada por Laboratório.
- **Atualização Ágil (Update):** Interface unificada para alteração de status operacional, alocação e especificações.
- **Exclusão Segura (Delete):** Remoção de ativos atrelada a confirmações de segurança do usuário.

## Arquitetura e Tecnologias

O código-fonte está desacoplado utilizando os padrões de projeto **MVC (Model-View-Controller)** para separação de responsabilidades e **DAO (Data Access Object)** para abstração da comunicação com o banco de dados.

- **Linguagem Base:** Java
- **Interface de Usuário (UI):** Java Swing (Implementação de formulários customizados via `JPanel` e `JOptionPane`)
- **Persistência de Dados:** Banco de Dados Relacional nativo via API **JDBC**
- **Gerenciador de Dependências:** Maven (`pom.xml`)

## Estrutura do Repositório

O projeto segue boas práticas de organização de pacotes:

- `br.com.example.model/`: Entidades de domínio (POJOs), abstrações e herança.
- `br.com.example.controller/`: Regras de validação, formatação e orquestração de dados entre View e DAO.
- `br.com.example.DAO/`: Instruções SQL (Queries, Inserts, Updates, Deletes) e mapeamento objeto-relacional manual.
- `br.com.example.view/`: Camada de apresentação e interação direta com o usuário final.
- `br.com.example.conexao/`: Design Pattern *Singleton/Factory* para instanciar e fornecer a conexão com o Banco de Dados.
- `criacao_banco_relacional_projeto.sql`: Script DDL para recriação do *schema* de banco de dados e suas tabelas.

## Como Configurar e Executar

1. **Clonar o Repositório:** Faça o clone local do projeto.
2. **Banco de Dados:** Execute o arquivo `criacao_banco_relacional_projeto.sql` no seu SGBD (ex: MySQL) para criar a estrutura relacional necessária.
3. **Credenciais:** Acesse o pacote `br.com.example.conexao` e atualize a string de conexão, usuário e senha para refletir o seu ambiente local.
4. **Build e Run:** Sincronize as dependências do Maven (se houver) e execute a aplicação a partir do ponto de entrada em `Main.java`.