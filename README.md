# Budgeting — Assistente Financeiro com IA
<p align="center">
  <img src="https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Spring_Boot-4.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" />
  <img src="https://img.shields.io/badge/Spring_AI-OpenAI-412991?style=for-the-badge" />
  <img src="https://img.shields.io/badge/MySQL-9.6-4479A1?style=for-the-badge&logo=mysql&logoColor=white" />
</p>

## Sobre o projeto

O **Budgeting** é uma aplicação backend que utiliza inteligência artificial para permitir o gerenciamento de transações financeiras por meio de comandos de voz.

A proposta é tornar o registro e a consulta de despesas mais simples e naturais, permitindo que o usuário interaja com um assistente financeiro sem precisar realizar manualmente cada operação.

A aplicação recebe um arquivo de áudio, realiza sua transcrição, utiliza IA para interpretar a intenção do usuário e executa operações reais no sistema, como cadastrar ou consultar transações financeiras.

Ao finalizar o processamento, uma resposta é gerada e convertida novamente em áudio, proporcionando uma experiência de interação por voz.

## Funcionalidades

- **Transcrição de áudio:** recebe arquivos de áudio e converte a fala em texto utilizando o modelo Whisper da OpenAI.
- **Interpretação com IA:** identifica a intenção do usuário e extrai as informações necessárias para executar o comando.
- **Registro de transações:** permite cadastrar despesas financeiras a partir de comandos de voz.
- **Consulta de transações:** permite consultar transações financeiras de acordo com sua categoria.
- **Execução de ferramentas (Tool Calling):** utiliza os recursos do Spring AI para permitir que o modelo acione métodos reais da aplicação.
- **Resposta em áudio:** converte a resposta gerada pela IA em áudio utilizando Text-to-Speech.

## Como funciona

O fluxo principal da aplicação acontece nas seguintes etapas:

1. O usuário envia um arquivo de áudio contendo um comando financeiro.
2. A aplicação utiliza o Whisper para transformar o áudio em texto.
3. O texto transcrito é enviado ao modelo de IA.
4. A IA interpreta a intenção do usuário e identifica qual operação precisa ser realizada.
5. Por meio de Tool Calling, o modelo aciona o caso de uso correspondente.
6. A aplicação executa a operação e retorna o resultado.
7. A resposta é convertida em áudio e enviada ao usuário.

### Exemplo de interação

**Usuário:**

> Gastei 50 reais no mercado.

**Processamento:**

- Transcrição do comando.
- Identificação da intenção de registrar uma despesa.
- Extração da descrição, valor e categoria.
- Execução da ferramenta responsável por persistir a transação.

**Resposta:**

O assistente confirma o registro da transação e retorna a resposta em áudio.

## Tecnologias utilizadas

| Tecnologia      | Finalidade                                        |
| --------------- | ------------------------------------------------- |
| Java 25         | Linguagem de programação                          |
| Spring Boot     | Estrutura da aplicação backend                    |
| Spring AI       | Integração com modelos de inteligência artificial |
| OpenAI Whisper  | Transcrição de áudio                              |
| OpenAI          | Interpretação dos comandos                        |
| Text-to-Speech  | Geração de respostas em áudio                     |
| Spring Data JPA | Persistência de dados                             |
| Hibernate       | Mapeamento objeto-relacional                      |
| MySQL           | Banco de dados                                    |
| Gradle          | Gerenciamento de dependências e build             |
| Docker Compose  | Inicialização do banco de dados                   |

## Como executar a aplicação

### Pré-requisitos

Antes de iniciar, é necessário ter instalado:

- JDK 25 ou superior compatível.
- Docker e Docker Compose.
- Uma chave de API da OpenAI.

### 1. Clone o repositório

```bash
git clone https://github.com/fausantosdev/budgeting.git

cd budgeting
```

### 2. Configure a variável de ambiente

A aplicação utiliza uma chave da API da OpenAI para acessar os serviços de inteligência artificial.

Configure a variável de ambiente:

```bash
export OPENAPI_API_KEY=sua_chave_api
```

No Windows PowerShell:

```powershell
$env:OPENAPI_API_KEY="sua_chave_api"
```

### 3. Inicie a aplicação

Com o Docker em execução, utilize o Gradle Wrapper:

```bash
./gradlew bootRun
```

No Windows:

```powershell
.\gradlew.bat bootRun
```

O projeto possui integração com Docker Compose para inicialização do banco de dados MySQL durante o desenvolvimento.

Após a inicialização, a aplicação estará disponível em:

```text
http://localhost:8080
```

## Como testar o fluxo principal

O principal fluxo pode ser testado enviando um arquivo de áudio para o endpoint responsável pelo processamento com IA.

### Processar um comando de voz

**Endpoint:**

```http
POST /transactions/ai
```

**Content-Type:**

```text
multipart/form-data
```

**Parâmetro:**

| Campo | Tipo | Descrição                                      |
| ----- | ---- | ---------------------------------------------- |
| file  | File | Arquivo de áudio contendo o comando financeiro |

Exemplo utilizando cURL:

```bash
curl -X POST http://localhost:8080/transactions/ai \
  -F "file=@./audio.mp3" \
  --output resposta.mp3
```

A aplicação processará o áudio, interpretará o comando, executará a operação correspondente e retornará um arquivo de áudio com a resposta.

### Consultar transações por categoria

**Endpoint:**

```http
GET /transactions/{category}
```

Categorias disponíveis:

- `GROCERIES`
- `PHARMA`
- `AUTO`

Exemplo:

```http
GET http://localhost:8080/transactions/GROCERIES
```

### Cadastrar uma transação manualmente

**Endpoint:**

```http
POST /transactions
```

Exemplo de corpo da requisição:

```json
{
  "description": "Compras no supermercado",
  "category": "GROCERIES",
  "amount": 5000
}
```

## Melhoria implementada

Uma das melhorias implementadas foi ampliar a interação com o assistente financeiro para além do processamento de comandos de voz.

Após interpretar a solicitação e executar a operação correspondente, a aplicação também utiliza Text-to-Speech para transformar a resposta gerada pela IA em áudio.

Dessa forma, o fluxo não se limita a receber e interpretar comandos falados: ele também permite que o usuário receba um retorno por voz, tornando a experiência mais próxima de uma conversa com um assistente financeiro.

## Aprendizados

Durante o desenvolvimento deste projeto, foi possível aprofundar conhecimentos em:

- Integração de aplicações Java com serviços de inteligência artificial utilizando Spring AI.
- Processamento e transcrição de arquivos de áudio.
- Utilização de Tool Calling para conectar modelos de IA a funcionalidades reais da aplicação.
- Desenvolvimento de APIs REST com Spring Boot.
- Organização de responsabilidades utilizando uma arquitetura em camadas, separando domínio, casos de uso e infraestrutura.
- Persistência de dados utilizando Spring Data JPA e MySQL.
- Processamento de respostas com Text-to-Speech.
- Integração entre diferentes serviços e tecnologias para construir uma solução funcional.

---

## Autor

**Flávio Santos**

Desenvolvedor Web | Backend Developer

- GitHub: [@fausantosdev](https://github.com/fausantosdev)
- LinkedIn: [linkedin.com/in/fausantosdev](https://www.linkedin.com/in/fausantosdev/)

---

<p align="center">
&#x20; Desenvolvido como projeto final do desafio DIO Spring Boot.
</p>
