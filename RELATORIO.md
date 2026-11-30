# Relatório da atividade

## Integrantes
Preencher com os nomes dos integrantes.

## Prompts utilizados
- Analisar o projeto e explicar sua arquitetura e estado atual.
- Adicionar prioridade `LOW`, `MEDIUM` ou `HIGH` e filtros de tarefas por título/status.
- Criar testes de integração da API e continuar a validação do trabalho.

## Plano proposto pelo Copilot
1. Adicionar prioridade ao domínio, DTOs e interface web.
2. Implementar filtros opcionais por título e status na camada Repository, expostos por Service e Controller.
3. Cobrir o CRUD, validação, filtros e respostas HTTP com testes.
4. Executar os testes e revisar o diff.

## Alterações aceitas e rejeitadas
As alterações do plano foram implementadas. Foram adicionados os valores de prioridade, os filtros de título/status, respostas JSON 400 para parâmetros e corpos inválidos e testes de integração com MockMvc. Nenhuma dependência foi adicionada.

## Evidências de testes
Execução de `mvn test` usando uma instalação temporária do Maven 3.9.9:
- `BUILD SUCCESS`
- 10 testes executados: 5 de integração e 5 unitários
- 0 falhas e 0 erros
- `git diff --check` sem erros de whitespace

## Erro investigado e causa raiz
O comando `mvn` não estava disponível no `PATH` do terminal. Uma instalação temporária do Maven permitiu executar a suíte com sucesso. A inicialização da aplicação pelo debugger falhou durante o build; não foi possível confirmar a causa específica dessa falha nem validar a aplicação em execução.

O erro didático de trocar temporariamente `/api/tasks` por `/api/task` no frontend não foi reproduzido. A rota correta continua sendo `/api/tasks`.

## Resultado do code review
Não foram identificados achados críticos ou altos no diff. A arquitetura Controller -> Service -> Repository foi preservada, as respostas de erro não incluem stack traces e os testes cobrem filtros combinados e individuais, validações e operações CRUD. A interface ainda precisa de validação manual com a aplicação em execução.

## Aprendizados
- Testes MockMvc verificam o contrato HTTP atravessando Controller, Service, Repository e H2.
- Filtros opcionais precisam ser cobertos tanto juntos quanto separadamente.
- A validação de interface requer iniciar a aplicação e exercitar o fluxo no navegador.
