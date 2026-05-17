# AT2 - CRUD de Estoque com Kotlin + Ktor + Supabase

## Descrição

API REST desenvolvida em Kotlin utilizando Ktor para gerenciamento de produtos e estoque.

O projeto utiliza Supabase/PostgreSQL para persistência dos dados e implementa operações completas de CRUD para produtos e itens de estoque.

---

## Tecnologias Utilizadas

* Kotlin
* Ktor
* Supabase
* PostgreSQL
* kotlinx.serialization
* Gradle Kotlin DSL

---

## Estrutura do Projeto

```text
src/main/kotlin
 ├── config
 ├── model
 ├── route
 ├── service
```

---

## Funcionalidades

### Produtos

| Método | Endpoint       |
| ------ | -------------- |
| GET    | /products      |
| GET    | /products/{id} |
| POST   | /products      |
| PUT    | /products/{id} |
| DELETE | /products/{id} |

### Estoque

| Método | Endpoint    |
| ------ | ----------- |
| GET    | /stock      |
| GET    | /stock/{id} |
| POST   | /stock      |
| PUT    | /stock/{id} |
| DELETE | /stock/{id} |

### Resumo de Estoque

| Método | Endpoint       |
| ------ | -------------- |
| GET    | /stock/summary |

---

## Banco de Dados

### Tabelas

* products
* stock_items

### View

* stock_summary

---

## Variáveis de Ambiente

Configure as seguintes variáveis:

```text
SUPABASE_URL=sua_url_do_supabase
SUPABASE_KEY=sua_chave_publicavel
```

---

## Como Executar

### 1. Clone o repositório

```bash
git clone URL_DO_REPOSITORIO
```

### 2. Abra no Android Studio ou IntelliJ

### 3. Configure as variáveis de ambiente

### 4. Execute o projeto

```bash
./gradlew run
```

ou execute diretamente pela IDE.

---

## Autor

Raphael Pedretti da Silva
