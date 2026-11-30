# Relatório da atividade

## Integrantes
Rafael Henrique da Silva Nicacio; João Lucas Ferreira Campos.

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

Validação manual da interface com a aplicação em execução:
- Criar e listar uma tarefa com prioridade.
- Filtrar por título sem diferenciar maiúsculas/minúsculas e por status.
- Editar status e prioridade e confirmar os valores atualizados na lista.
- Excluir a tarefa após a confirmação; a lista final ficou vazia.

## Erro investigado e causa raiz
O diretório de trabalho veio de um ZIP com histórico Git independente do remoto. A branch inicial não tinha ancestral comum com `origin/main`; além disso, a prioridade e os filtros já tinham sido incorporados ao remoto pelo PR #1. Para evitar um PR duplicado, a branch desta alteração foi criada a partir de `origin/main`.

O comando `mvn` não está no `PATH` do terminal, e o build pelo debugger falhou. Usei uma instalação temporária do Maven 3.9.9 para executar os testes e iniciar a aplicação; a interface e a API responderam corretamente. A causa específica da falha do debugger não foi confirmada.

O erro didático de trocar `/api/tasks` por `/api/task` no frontend não foi reproduzido.

## Resultado do code review
Não foram identificados achados críticos ou altos. A arquitetura Controller -> Service -> Repository foi preservada, as respostas de erro não expõem stack traces e os testes cobrem filtros combinados e individuais, validações e operações CRUD. O fluxo principal da interface foi validado manualmente no navegador.

## Aprendizados
- Verificar a ancestralidade Git e o estado do remoto antes de abrir um PR evita comparações inválidas.
- Testes MockMvc cobrem o contrato HTTP atravessando Controller, Service, Repository e H2.
- Filtros opcionais precisam ser testados combinados e separadamente.
- A aplicação e o fluxo visual podem ser validados com Maven temporário mesmo quando `mvn` não está no `PATH`.
