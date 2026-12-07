# Descrição da Tarefa Jenkins

## Objetivo

Montar uma versão inicial de um processo de **build e teste automáticos** utilizando o **Jenkins** integrado com o **GitHub**.

## Entregáveis

1. Uma apresentação do **Google Presentation** com vídeos anexos (indicados abaixo);
2. Fontes dos métodos (utilizados como exemplos para os builds);
3. Link do projeto no **GitHub**.

## Data de Entrega

Até o dia **18/03/2022**.

---

## O que fazer

1. Configurar uma máquina local com o Jenkins e integrá-lo com um projeto pessoal no GitHub.
2. Criar um fonte em Java (ou qualquer linguagem da preferência do aluno) com 2 métodos simples (por exemplo, conversão de temperatura de Fahrenheit (F) para Celsius (C) e outro de F para C).
3. Criar (no mínimo) 2 casos de teste para o método.
4. Configurar o Jenkins com o projeto no GitHub e realizar os seguintes cenários:

### Cenários (com vídeo)

| #   | Cenário           | Execução | Resultado esperado                                                                                                                                                  |
| --- | ----------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 4.1 | **Cenário 1**     | Manual   | Build feito com sucesso e o conjunto de casos de teste também executado com sucesso.                                                                                |
| 4.2 | **Cenário 2**     | Manual   | O build falha durante o processo de compilação dos fontes.                                                                                                          |
| 4.3 | **Cenário 3**     | Manual   | Build feito com sucesso, mas o teste falha (causar erros em um dos métodos para que os casos de teste relacionados falhem) — deve gerar um build **"instável"**.    |
| 4.4 | **Cenário 4**     | Agendada | Configurar o Jenkins para realizar o build em horário agendado e mostrá-lo executando o job sem intervenção — build e testes executam com sucesso.                  |
| 4.5 | **Cenário Bônus** | Manual   | Com métrica de **cobertura de código** ativada: build e testes executados com sucesso, e a porcentagem de cobertura de código realizada pelos testes é apresentada. |

---

## Observações

- Não haverá limite máximo de slides.
- Imaginem que vocês estão montando um curso/apresentação para alguém da nossa área (amigos de trabalho ou chefe) — isso pode até ser utilizado como algo para o portfólio de vocês!
- Sejam objetivos, mas não omitam passos importantes do processo. O objetivo **não** é ensinar a instalar o Jenkins, e sim:
  - como montar o job;
  - configurar a ligação com o projeto no GitHub;
  - descrever brevemente o projeto e os casos de teste;
  - demonstrar o funcionamento do build nos cenários descritos (e as métricas de cobertura de código com testes).
- Para os vídeos, usem uma ferramenta de captura de tela (recomendado: **OBS**), coloquem no Google Drive/canal do YouTube e adicionem os links dos vídeos na apresentação.
