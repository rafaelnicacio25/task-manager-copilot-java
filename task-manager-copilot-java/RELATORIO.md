# Relatório da atividade

## Integrantes

- Preencher com os nomes dos integrantes.

## Prompts utilizados

- Solicitei a leitura do `README.md`, `AGENTS.md`, `pom.xml`, template do relatório e instruções/Skills, com análise dos requisitos, do que já estava implementado, do que faltava, de possíveis erros e da sequência de execução, sem alterar arquivos.
- Depois da preparação do ambiente e da clonagem do repositório, autorizei o início da implementação com: “então começa”.
- Para a etapa de documentação, solicitei a inclusão das instruções e Skills ausentes no clone e o preenchimento do relatório com fatos confirmados.

## Plano proposto pelo Copilot

1. Adicionar a prioridade `LOW`, `MEDIUM` ou `HIGH` ao domínio, DTOs, serviço, API e frontend.
2. Implementar filtros opcionais por título e status no `GET /api/tasks`, permitindo uso separado ou combinado e busca de título sem diferenciar maiúsculas de minúsculas.
3. Atualizar os testes do serviço e testar a consulta do repositório com H2.
4. Atualizar os exemplos de API e executar os testes e uma verificação HTTP.
5. Incluir as instruções e Skills descritas no README e registrar o trabalho neste relatório.

## Alterações aceitas e rejeitadas

- Aceitas: prioridade obrigatória para cada tarefa; filtros independentes/combinados; busca parcial de título sem diferenciar maiúsculas e minúsculas; testes sem dependências adicionais.
- Rejeitadas: nenhuma alteração foi explicitamente rejeitada.

## Evidências de testes

- `mvn test`: `BUILD SUCCESS`; 9 testes executados, 0 falhas e 0 erros.
- Verificação HTTP da API: criação e atualização de tarefa com prioridade; busca por título, filtro por status e filtros combinados retornaram os resultados esperados.
- `git diff --check`: sem erros de whitespace.
- A validação visual manual da interface no navegador ainda deve ser feita pelos integrantes.

## Erro investigado e causa raiz

- O Maven retornou `MissingProjectException` informando que não encontrou `pom.xml` em `C:\Users\João Lucas\Downloads\task-manager-copilot-java`.
- Causa raiz: o terminal estava na pasta externa; o `pom.xml` está na pasta interna do projeto. Executar o Maven a partir da pasta que contém o `pom.xml` resolveu o problema.
- A instalação também exigiu configurar `JAVA_HOME` para o JDK 21 e disponibilizar o Maven no `PATH`.
- A depuração controlada sugerida no laboratório, alterando temporariamente a rota para `/api/task`, ainda não foi realizada.

## Resultado do code review

- O diff da implementação foi revisado antes do commit e `git diff --check` passou.
- A revisão formal usando a Skill `code-review` ainda está pendente; deve ser feita antes da entrega final.

## Aprendizados

- Maven precisa ser executado no diretório que contém o `pom.xml`; a raiz Git pode ser uma pasta diferente.
- A arquitetura mantém controller, service e repository separados.
- Testes de integração do repositório confirmam os filtros no H2, além dos testes unitários do serviço.
- Revisar o diff e o status do Git evita incluir artefatos compilados em commits.

## Histórico Git

- Branch: `aluno/joao-lucas`.
- Commit da implementação: `dbaef8a` — `Add task priority and filters`.
- O relatório e as instruções/Skills foram adicionados em um commit separado da implementação.
