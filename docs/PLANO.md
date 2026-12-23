# Plano

O objetivo é entender RAG por dentro. O sistema cresce em etapas pequenas: cada uma entrega código, testes, um comando para experimentar e um PDF, em um pull request próprio.

## Etapas

1. Projeto, Docker e primeiros embeddings, com similaridade
2. Divisão do texto em trechos
3. Busca em memória
4. Resposta do Gemini com fontes
5. Medição da qualidade com cerca de 20 perguntas
6. Banco vetorial com pgvector
7. Leitura de PDF e DOCX, com páginas
8. Empresas, login e convites
9. Setores e filtro na busca
10. Envio e processamento de documentos
11. Conversas com memória
12. Telas em React
13. Comparação com a versão curta do Spring AI

## Decisões

**Tecnologia**
- Java 21, Spring Boot e Spring AI, usado em peças separadas para cada passo do RAG ficar visível no código.
- Embeddings com o `bge-m3`, local, no Ollama. Respostas com o plano gratuito do Gemini, então só entram documentos fictícios.
- PostgreSQL com pgvector, a partir da etapa 6. Telas em React, TypeScript e Tailwind.
- Tudo roda no computador local, com Docker.

**Respostas**
- A IA usa só os trechos encontrados. Se a informação não estiver neles, diz que não encontrou nos documentos a que a pessoa tem acesso. A frase é sempre a mesma, para não revelar que existe um documento restrito.
- Toda resposta cita o documento e, quando houver, a página.

**Empresas, pessoas e setores**
- Cada pessoa pertence a uma empresa e pode estar em mais de um setor.
- Cada documento é liberado para um ou mais setores ou para a empresa toda. O filtro acontece na busca, antes de a IA receber qualquer trecho.
- O administrador gerencia pessoas, setores e documentos e vê todos os documentos. O funcionário usa o chat.
- A empresa se cadastra sozinha, e o administrador convida as pessoas por link.
- Um setor só pode ser excluído quando não tem pessoas nem documentos.

**Documentos**
- Formatos: Markdown e TXT, depois PDF com texto e DOCX. PDF escaneado fica de fora.
- Uma nova versão substitui a anterior.

**Conversas**
- São particulares: nem o administrador as lê.
- Se a pessoa perde o acesso a um documento, as respostas baseadas nele ficam indisponíveis no histórico e não voltam para a IA.
