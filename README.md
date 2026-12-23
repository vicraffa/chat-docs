# chat-docs

Chat com IA em que cada empresa envia seus documentos e os funcionários fazem perguntas sobre eles. As respostas saem só dos documentos que a pessoa pode ver, sempre com a fonte.

É um projeto de estudo de RAG (*Retrieval-Augmented Generation*, ou geração de texto apoiada em busca), construído em etapas pequenas. Cada etapa tem um PDF que explica o que foi feito, por que e como.

## Etapas

| Etapa | Assunto | Explicação |
|---|---|---|
| 1 | Embeddings e similaridade | [PDF](docs/etapa-01-embeddings.pdf) |

As próximas etapas e as decisões do projeto estão em [docs/PLANO.md](docs/PLANO.md).

## Como rodar

Você precisa do Docker e do Java 21.

```powershell
docker compose up -d        # na primeira vez, baixa o Ollama e o modelo de embeddings (1,2 GB)
docker compose wait modelos # espera o modelo terminar de baixar
cd api
.\mvnw -q spring-boot:run
```

Digite uma pergunta, como `Quando posso tirar férias?`, e veja quais frases têm o significado mais próximo.

Para rodar os testes, use `.\mvnw test` na pasta `api`. Os que dependem do modelo são pulados se o Ollama estiver parado.
