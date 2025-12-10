# 🎬 Sistema de Locação de Mídias

Aplicação web para gerenciamento de locação de mídias (filmes, séries etc.), desenvolvida em **Java** utilizando **JSP/Servlets**, padrão **MVC** e acesso a banco de dados **MariaDB**.

O projeto inclui funcionalidades para cadastro e gerenciamento de:

- Clientes  
- Atores  
- Gêneros  
- Cidades e Estados  
- Classificações etárias e internas  
- Mídias  
- Exemplares  
- Locações  
- Tipos  

---

## 📁 Estrutura do Projeto

O repositório segue a estrutura tradicional de projetos **Java Web (JSP)** criados no **NetBeans**, incluindo:

```
src/
└── java/
└── locacaomidias/
├── controladores/ # Servlets
├── dao/ # Acesso ao banco de dados (DAO)
├── entidades/ # Classes de domínio (Models)
├── servicos/ # Regras de negócio
├── jdbc/ # ConnectionFactory para MariaDB
└── utils/ # Utilidades gerais

web/
├── WEB-INF/
├── clientes/
├── generos/
├── midias/
├── tipos/
├── atores/
├── locacoes/
├── cidades/
├── estados/
└── ... # JSPs de listagem, criação, edição e exclusão
```
---

## ▶️ Como Executar o Projeto
✔️ Requisitos

- Java 8+
- GlassFish
- MariaDB 10+
- NetBeans

✔️ Passo a passo

- Clone o repositório:
```
git clone https://github.com/GabryelRickheim/locacao-midias.git
```
- Importe o projeto no NetBeans:

  - Arquivo → Abrir Projeto → escolha a pasta locacao-midias.

- Configure o servidor de aplicação

- Certifique-se de criar o banco locacao_midias no MariaDB.

- Ajuste as credenciais no arquivo:

```
src/java/locacaomidias/jdbc/ConnectionFactory.java
```

- Execute o projeto no NetBeans (Run Project).

---

## 🧩 Funcionalidades Principais

Cada entidade possui o fluxo completo de CRUD:

- Listagem

- Cadastro

- Edição

- Exclusão

Essas operações são implementadas com:

- JSPs para renderização das telas

- Servlets para controle das requisições

- DAOs para persistência

- Classes de serviços para regras de negócio
