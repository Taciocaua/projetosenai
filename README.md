# Sistema de Controle de Equipamentos Patrimoniais

## Objetivo

API REST para controle de equipamentos institucionais, permitindo cadastrar equipamentos, responsáveis, registrar retiradas e devoluções, e gerenciar manutenções envolvendo um ou mais equipamentos.

---

## Tecnologias Utilizadas

- Java 21
- Spring Boot 4.1.0
- Spring Data JPA
- Spring Security (autenticação básica)
- Hibernate
- Banco de dados H2 (em memória)
- Maven

---

## Como Executar o Projeto

### Pré-requisitos

- Java 21 ou superior instalado
- Maven instalado
- IntelliJ IDEA (ou outra IDE de sua preferência)

### Passos

1. Extraia o arquivo ZIP do projeto
2. Abra o IntelliJ IDEA e clique em **Open**
3. Selecione a pasta `produtos` (que contém o arquivo `pom.xml`)
4. Aguarde o IntelliJ baixar as dependências do Maven
5. Execute a classe `ProdutosApplication.java`
6. A aplicação estará disponível em: `http://localhost:8080`

---

## Configuração do Banco de Dados

O projeto utiliza o banco **H2 em memória**, sem necessidade de instalação ou configuração adicional.

As configurações estão em `src/main/resources/application.properties`:

```
spring.datasource.url=jdbc:h2:mem:produtosdb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
```

O console do H2 pode ser acessado em: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:produtosdb`
- Usuário: `sa`
- Senha: *(deixar em branco)*

> **Atenção:** por ser um banco em memória, os dados são apagados ao reiniciar a aplicação.

---

## Autenticação

As rotas **GET** são públicas e não exigem autenticação.

As rotas **POST, PUT, PATCH e DELETE** são protegidas e exigem autenticação básica (Basic Auth):

| Campo    | Valor      |
|----------|------------|
| Usuário  | `admin`    |
| Senha    | `admin123` |

Caso tente acessar uma rota protegida sem autenticação, a API retorna **401 Unauthorized**.

---

## Endpoints

### Equipamentos

| Método | Rota | Autenticação | Descrição |
|--------|------|-------------|-----------|
| GET | `/equipamentos` | Não | Lista todos os equipamentos |
| GET | `/equipamentos/{id}` | Não | Busca equipamento por ID |
| POST | `/equipamentos` | Sim | Cadastra novo equipamento |
| PUT | `/equipamentos/{id}` | Sim | Atualiza equipamento completo |
| PATCH | `/equipamentos/{id}/estado?estado=BOM` | Sim | Altera estado de conservação |
| DELETE | `/equipamentos/{id}` | Sim | Remove equipamento |

### Responsáveis

| Método | Rota | Autenticação | Descrição |
|--------|------|-------------|-----------|
| GET | `/responsaveis` | Não | Lista todos os responsáveis |
| GET | `/responsaveis/{id}` | Não | Busca responsável por ID |
| POST | `/responsaveis` | Sim | Cadastra novo responsável |
| PUT | `/responsaveis/{id}` | Sim | Atualiza responsável completo |
| DELETE | `/responsaveis/{id}` | Sim | Remove responsável |

### Movimentações

| Método | Rota | Autenticação | Descrição |
|--------|------|-------------|-----------|
| GET | `/movimentacoes` | Não | Lista todas as movimentações |
| GET | `/movimentacoes/{id}` | Não | Busca movimentação por ID |
| POST | `/movimentacoes` | Sim | Registra retirada de equipamento |
| PATCH | `/movimentacoes/{id}/devolver` | Sim | Registra devolução de equipamento |

### Manutenções

| Método | Rota | Autenticação | Descrição |
|--------|------|-------------|-----------|
| GET | `/manutencoes` | Não | Lista todas as manutenções |
| GET | `/manutencoes/{id}` | Não | Busca manutenção por ID |
| POST | `/manutencoes` | Sim | Cadastra nova manutenção |
| PUT | `/manutencoes/{id}` | Sim | Atualiza descrição da manutenção |
| PATCH | `/manutencoes/{id}/equipamentos` | Sim | Adiciona equipamentos à manutenção |
| PATCH | `/manutencoes/{id}/finalizar` | Sim | Finaliza manutenção |
| DELETE | `/manutencoes/{id}` | Sim | Remove manutenção |

---

## Exemplos de Requisição e Resposta JSON

### Equipamentos

#### POST /equipamentos
**Requisição:**
```json
{
  "nome": "Notebook Dell",
  "codigoPatrimonio": "PAT-001",
  "descricao": "Notebook para uso em aula",
  "estadoConservacao": "BOM"
}
```
**Resposta (201 Created):**
```json
{
  "id": 1,
  "nome": "Notebook Dell",
  "codigoPatrimonio": "PAT-001",
  "descricao": "Notebook para uso em aula",
  "estadoConservacao": "BOM",
  "disponivel": true
}
```

#### GET /equipamentos
**Resposta (200 OK):**
```json
[
  {
    "id": 1,
    "nome": "Notebook Dell",
    "codigoPatrimonio": "PAT-001",
    "descricao": "Notebook para uso em aula",
    "estadoConservacao": "BOM",
    "disponivel": true
  }
]
```

#### PUT /equipamentos/1
**Requisição:**
```json
{
  "nome": "Notebook Dell Atualizado",
  "codigoPatrimonio": "PAT-001",
  "descricao": "Notebook atualizado",
  "estadoConservacao": "REGULAR"
}
```
**Resposta (200 OK):**
```json
{
  "id": 1,
  "nome": "Notebook Dell Atualizado",
  "codigoPatrimonio": "PAT-001",
  "descricao": "Notebook atualizado",
  "estadoConservacao": "REGULAR",
  "disponivel": true
}
```

#### PATCH /equipamentos/1/estado?estado=DANIFICADO
**Resposta (200 OK):**
```json
{
  "id": 1,
  "nome": "Notebook Dell",
  "codigoPatrimonio": "PAT-001",
  "descricao": "Notebook para uso em aula",
  "estadoConservacao": "DANIFICADO",
  "disponivel": true
}
```

---

### Responsáveis

#### POST /responsaveis
**Requisição:**
```json
{
  "nome": "João Silva",
  "email": "joao.silva@escola.edu.br",
  "setor": "Informática"
}
```
**Resposta (201 Created):**
```json
{
  "id": 1,
  "nome": "João Silva",
  "email": "joao.silva@escola.edu.br",
  "setor": "Informática"
}
```

#### GET /responsaveis
**Resposta (200 OK):**
```json
[
  {
    "id": 1,
    "nome": "João Silva",
    "email": "joao.silva@escola.edu.br",
    "setor": "Informática"
  }
]
```

---

### Movimentações

#### POST /movimentacoes
**Requisição:**
```json
{
  "equipamentoId": 1,
  "responsavelId": 1,
  "observacaoRetirada": "Retirado para aula prática"
}
```
**Resposta (201 Created):**
```json
{
  "id": 1,
  "equipamento": "Notebook Dell",
  "responsavel": "João Silva",
  "dataRetirada": "2026-06-27",
  "dataDevolucao": null,
  "status": "EM_ABERTO"
}
```

#### PATCH /movimentacoes/1/devolver
**Requisição:**
```json
{
  "observacao": "Devolvido em bom estado"
}
```
**Resposta (200 OK):**
```json
{
  "id": 1,
  "equipamento": "Notebook Dell",
  "responsavel": "João Silva",
  "dataRetirada": "2026-06-27",
  "dataDevolucao": "2026-06-27",
  "status": "FINALIZADA"
}
```

---

### Manutenções

#### POST /manutencoes
**Requisição:**
```json
{
  "descricao": "Troca de teclado e limpeza geral",
  "equipamentosIds": [1, 2]
}
```
**Resposta (201 Created):**
```json
{
  "id": 1,
  "descricao": "Troca de teclado e limpeza geral",
  "dataInicio": "2026-06-27",
  "dataFim": null,
  "status": "ABERTA",
  "equipamentos": ["Notebook Dell", "Projetor Epson"]
}
```

#### PATCH /manutencoes/1/equipamentos
**Requisição:**
```json
{
  "equipamentosIds": [3, 4]
}
```
**Resposta (200 OK):**
```json
{
  "id": 1,
  "descricao": "Troca de teclado e limpeza geral",
  "dataInicio": "2026-06-27",
  "dataFim": null,
  "status": "ABERTA",
  "equipamentos": ["Notebook Dell", "Projetor Epson", "Roteador TP-Link", "Kit Arduino"]
}
```

#### PATCH /manutencoes/1/finalizar
**Resposta (200 OK):**
```json
{
  "id": 1,
  "descricao": "Troca de teclado e limpeza geral",
  "dataInicio": "2026-06-27",
  "dataFim": "2026-06-27",
  "status": "FINALIZADA",
  "equipamentos": ["Notebook Dell", "Projetor Epson"]
}
```

---

## Exemplos de Erros

### 404 — Recurso não encontrado
```json
{
  "status": 404,
  "erro": "Recurso não encontrado",
  "mensagem": "Equipamento não encontrado."
}
```

### 400 — Equipamento indisponível
```json
{
  "status": 400,
  "erro": "Regra de negócio violada",
  "mensagem": "Equipamento indisponível."
}
```

### 400 — Equipamento danificado
```json
{
  "status": 400,
  "erro": "Regra de negócio violada",
  "mensagem": "Equipamento danificado não pode ser retirado. Envie-o para manutenção primeiro."
}
```

### 400 — Equipamento em manutenção
```json
{
  "status": 400,
  "erro": "Regra de negócio violada",
  "mensagem": "Este equipamento não pode ser retirado enquanto estiver em manutenção."
}
```

### 400 — Movimentação já finalizada
```json
{
  "status": 400,
  "erro": "Regra de negócio violada",
  "mensagem": "Esta movimentação já foi finalizada."
}
```

### 400 — Manutenção finalizada
```json
{
  "status": 400,
  "erro": "Regra de negócio violada",
  "mensagem": "Manutenção finalizada não pode ser alterada."
}
```

### 400 — Código de patrimônio duplicado
```json
{
  "status": 400,
  "erro": "Regra de negócio violada",
  "mensagem": "Código de patrimônio já cadastrado."
}
```

### 400 — Equipamento já em manutenção
```json
{
  "status": 400,
  "erro": "Regra de negócio violada",
  "mensagem": "O equipamento 'Notebook Dell' já está em manutenção."
}
```

### 401 — Não autenticado
```
HTTP 401 Unauthorized
```
*(Retornado ao tentar acessar POST, PUT, PATCH ou DELETE sem informar usuário e senha)*

---

## Organização do Projeto

```
src/main/java/br/com/senai/produtos/
├── config/         SecurityConfig.java
├── controller/     EquipamentoController, ResponsavelController,
│                   MovimentacaoController, ManutencaoController
├── service/        EquipamentoService, ResponsavelService,
│                   MovimentacaoService, ManutencaoService
├── repository/     EquipamentoRepository, ResponsavelRepository,
│                   MovimentacaoRepository, ManutencaoRepository
├── entity/         Equipamento, Responsavel, Movimentacao, Manutencao,
│                   EstadoConservacao, StatusMovimentacao, StatusManutencao
├── dto/            (Request e Response DTOs para cada entidade)
└── exception/      GlobalExceptionHandler, ErroResponse,
                    RecursoNaoEncontradoException, RegraNegocioException
```

---

## Relacionamentos entre Entidades

- `Movimentacao` → `Equipamento`: **@ManyToOne**
- `Movimentacao` → `Responsavel`: **@ManyToOne**
- `Manutencao` ↔ `Equipamento`: **@ManyToMany**

## Estados e Status

**EstadoConservacao:** `NOVO` | `BOM` | `REGULAR` | `DANIFICADO`

**StatusMovimentacao:** `EM_ABERTO` | `FINALIZADA`

**StatusManutencao:** `ABERTA` | `FINALIZADA` | `CANCELADA`
