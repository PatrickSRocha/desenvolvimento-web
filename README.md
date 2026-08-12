# DESENVOLVIMENTO-WEB

<p>Trabalho de desenvolvimento-web back-end UNINTER.</p>

## Objetivo

<p>Desenvolvimento de API para gerenciamento de loja com sistema de controle 
de clientes, produtos e pedidos.</p>

## Dados do projeto

- Desenvolvedor: Patrick Rocha
- Versão: 1.0

## Tecnologias usadas

- Java 21
- Spring Framework
- Maven
- Docker
- Hibernate
- MySQL

## Endpoints

| Método | Endpoint | Descrição |
|----|----|----|
| GET | /customers | Paginação de clientes. |
| GET | /customers/{id} | Buscar cliente. |
| POST | /customers | Criar cliente. |
| PATCH | /customers/{id}/name | Atualizar nome do cliente. |
| DELETE | /customers/{id} | Deletar cliente. |
<br>

| Método | Endpoint | Descrição |
|----|----|----|
| GET | /products | Paginação de produtos. |
| GET | /products/{id} | Buscar produto. |
| POST | /products | Criar produto. |
| PATCH | /products/{id}/name | Atualizar nome do produto. |
| PATCH | /products/{id}/price | Atualizar preço do produto. |
| PATCH | /products/{id}/add | Adicionar quantidade de produto. |
| PATCH | /products/{id}/remove | Remover quantidade de produto. |
| DELETE | /products/{id} | Deletar produto. |
<br>

| Método | Endpoint | Descrição |
|----|----|----|
| GET | /orders | Paginação de pedidos. |
| GET | /orders/{id} | Buscar pedido. |
| POST | /orders | Criar pedido. |
| PATCH | /orders/{id}/process | Processar pedido. |
| DELETE | /orders/{id} | Deletar pedido. |
<br>

## Como executar o projeto

### Executando o projeto pela primeira vez
1. Clonar o repositório - `git clone https://github.com/PatrickSRocha/desenvolvimento-web.git`
2. Entrar na pasta do projeto - `cd desenvolvimento-web`
3. Copiar o .env.example para .env.
   - No Windows (CMD) `copy .env.example .env`
   - No Linux, Mac ou PowerShell `cp .env.example .env`
4. Preencher o .env
5. Iniciar o Docker
6. Subir o container com a aplicação - `docker compose up`

### Executando o projeto existente
1. Entrar na pasta do projeto - `cd desenvolvimento-web`
2. Alterar para a branch main - `git checkout main`
3. Atualizar o projeto - `git pull origin main`
4. Verificar dados do .env
5. Iniciar o Docker
6. Subir o container com a aplicação - `docker compose up -d --build`