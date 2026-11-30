# Relatório da atividade

## Integrantes
Preencher com os nomes dos integrantes.

## Prompts utilizados
- Analisar o projeto e explicar sua arquitetura e estado atual.
- Adicionar prioridade e filtros opcionais por título e status.
- Criar testes de integração da API e continuar a validação do trabalho.

## Plano proposto pelo Copilot
1. Verificar os recursos já presentes em `main`.
2. Cobrir o contrato da API com testes MockMvc para CRUD, validação e filtros.
3. Garantir respostas JSON 400 para parâmetros e corpos inválidos.
4. Executar a suíte e revisar o diff.

## Alterações aceitas e rejeitadas
O recurso de prioridade e filtros já estava em `main` (PR #1). Nesta alteração foram adicionados testes de integração para criação, leitura, atualização, exclusão, filtros combinados e individuais e validação. O tratamento global passou a retornar `ApiError` para parâmetros e corpos inválidos. Nenhuma dependência foi adicionada.

## Evidências de testes
Execução de `mvn test` com Maven 3.9.9, na branch baseada em `origin/main`:
- `BUILD SUCCESS`
- 14 testes executados: 5 de integração, 4 de repositório e 5 de serviço
- 0 falhas e 0 erros
- `git diff --check` sem erros de whitespace

## Erro investigado e causa raiz
O diretório de trabalho veio de um ZIP com histórico Git independente do remoto. A branch inicial não tinha ancestral comum com `origin/main`; além disso, a prioridade e os filtros já tinham sido incorporados ao remoto pelo PR #1. Para evitar um PR duplicado, a branch desta alteração foi criada a partir de `origin/main`.

O comando `mvn` não está no `PATH` do terminal. Os testes foram executados com uma instalação temporária do Maven. A aplicação não foi validada em execução pelo debugger, que falhou durante o build; a causa específica dessa falha não foi confirmada.

O erro didático de trocar `/api/tasks` por `/api/task` no frontend não foi reproduzido.

## Resultado do code review
Não foram identificados achados críticos ou altos. A arquitetura Controller -> Service -> Repository foi preservada, as respostas de erro não expõem stack traces e os testes cobrem filtros combinados e individuais, validações e operações CRUD. A interface ainda precisa de validação manual no navegador.

## Aprendizados
- Verificar a ancestralidade Git e o estado do remoto antes de abrir um PR evita comparações inválidas.
- Testes MockMvc cobrem o contrato HTTP atravessando Controller, Service, Repository e H2.
- Filtros opcionais precisam ser testados combinados e separadamente.
