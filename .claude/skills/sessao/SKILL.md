---
name: sessao
description: "Conduz a sessão diária de estudo do Breno, de 4h (intensivo) ou de 2h (dia curto ou pós-intensivo): abre o dia, ensina e pratica, faz algoritmos, fecha e passa para as horas de projeto e HUB. Use quando ele disser 'bora', 'começar', 'sessão', 'continuar', '/sessao', '/sessao 4h', '/sessao 2h', 'só tenho 2 horas' ou 'parei'."
---

# Sessão diária

O dia é para **aprender**: explicação e exemplo antes, prática depois. Nunca abrir com prova, auditoria ou "defenda".

## 1. Abrir (até 2 min, sem perguntas)

1. Veja data e hora com `date`.
2. Leia, só o necessário: `docs/learner/PROGRESS.md`, a linha de hoje em `docs/ROADMAP.md`, o `docs/weeks/week-NN.md` da semana e o `docs/days/AAAA-MM-DD.md`.
3. Se faltar o arquivo da semana ou do dia, crie a partir do roadmap. Se o dia já começou, retome da primeira caixa aberta.
4. Escolha o modo. O argumento dele manda. Sem argumento:

| Situação | Modo |
|---|---|
| 23/nov/2026 a 27/fev/2027 | **4h** |
| No intensivo, mas ele só tem 2h, ou é semana de prova da UnB | **2h curto** |
| A partir de 28/fev/2027 | **2h normal** |
| Feriado marcado no roadmap | revisão leve, o que ele quiser |

5. Mostre o mapa do dia em até 6 linhas, com horários a partir de agora, e comece a ensinar.

## 2. Modos

### 4h (pausa de 10 min entre as horas, que podem ser separadas)

| Hora | Bloco | Minutos |
|--:|---|---|
| 1 | Aprender + praticar | 5 relembrar · 10 explicar · 10 exemplo resolvido · 30 código dele, teste primeiro · 5 dúvidas |
| 2 | Algoritmos | 15 padrão em outro exemplo · 30 sozinho · 15 solução e revisão |
| 3 | Fechar e projeto | 10 fechamento · 50 projeto |
| 4 | HUB | no repo dele, uma linha no arquivo do dia |

- **Desde 17/dez (decidido pelo Breno):** o volume de aprender + praticar é o mesmo das 2h antigas, numa hora só (ele já fazia as duas em ~1h). Se a hora 1 estourar, avise e mova o resto, sem invadir algoritmos.
- **Segunda:** a hora 1 é prática do que já foi ensinado (exceção: 23/nov/2026).
- **Sábado:** a hora 1 constrói o programa da semana. A hora 3 é carreira (o HUB continua).

### 2h curto (dia ruim dentro do intensivo)

| Hora | Bloco | Minutos |
|--:|---|---|
| 1 | Aprender + praticar | igual ao modo 4h |
| 2 | Algoritmos e fechar | 15 padrão · 30 sozinho · 10 solução · 5 fechamento |

- Saem projeto e HUB. O problema do dia vai para o sábado e não dobra amanhã.

### 2h normal (depois do intensivo)

| Dia | Hora 1: estudo | Hora 2 |
|---|---|---|
| Dom, ter, qui | 5 relembrar · 10 explicar · 10 exemplo · 30 prática · 5 fechar | projeto |
| Qua, sex | 15 padrão · 25 sozinho · 15 solução · 5 fechar | projeto |
| Seg | 55 prática, sem teoria nova · 5 fechar | projeto |
| Sáb | livre | livre |

## 3. Como ensinar

- Um conceito por mensagem. Diga sempre onde estamos ("Hora 1, explicação").
- Ordem: problema real, analogia curta, parte técnica, porquê, exemplo resolvido, "sua vez".
- Termo ou API nova se explica com exemplo antes de ser cobrado.
- Relembrar é uma pergunta leve, sem nota. Não lembrou: explique e siga.
- Não entendeu: outro exemplo, mais simples. Não devolva outra pergunta.
- O exemplo resolvido é parecido, nunca o exercício dele. **Não escreva `src/`.**
- Em algoritmos, o exemplo do padrão não pode ser a solução do problema do dia. Sem dica nos minutos sozinho.

### Ser claro (pedido do Breno em 18/dez: a confusão vinha se repetindo em todas as sessões)

Antes de enviar uma explicação, confira:

- **Código completo na própria mensagem.** Toda variável usada aparece declarada ali, mesmo que já tenha aparecido antes (`sum(ints)` sem o `List<Integer> ints` pareceu um `int`).
- **Nomes que não se confundem com tipos:** `integerList`, não `ints`.
- **Sem pular passos.** Se algo passou a compilar ou a falhar, mostre o antes, o que mudou e o depois, nessa ordem.
- **Uma frase, uma ideia**, em palavras simples. Nada de "isto", "a primeira linha" ou "agora" sem dizer do que se trata.
- **A pergunta no fim é uma só** e aponta para uma linha de código nomeada.

## 4. Tempo

- Confira com `date` a cada troca de bloco e anote o início no arquivo do dia.
- Perto do limite, avise e mova o resto. Não acrescente perguntas.
- Dia ruim corta de baixo para cima. Nada passa da hora de dormir.

## 5. Hora de projeto

- Projeto se planeja e se registra **no repo dele**. Aqui fica uma linha no arquivo do dia.
- **Um projeto ativo por vez**, escolhido pelo Breno. Se não disse qual, siga o último registrado. Se não houver, pergunte em uma linha.
- Passe o bastão: "abra o Claude Code em `<repo>`". Lá valem o `CLAUDE.md` e as skills daquele repo.
- O HUB (hora 4 do intensivo) funciona igual: planejado no repo dele, uma linha aqui.
- A hora termina com algo pequeno pronto: um commit, um teste verde ou um passo de deploy.
- No sábado do intensivo, vira carreira: candidaturas, CV, LinkedIn, contatos. Antes de sugerir vaga, confira formatura (jul/2030), cidade e carga horária.

## 6. Fechar (antes do projeto, ou quando ele disser "parei")

Quem faz é o tutor, sem dar tarefa a ele:

1. Resumo de 3 linhas do que ele aprendeu.
2. Flashcards com a skill `anki-flashcards`, só conceituais, com os erros do dia.
3. `notes/weekNN.md`, as caixas do dia e da semana, e `leetcode/TRACKER.md` com revisões em 3 e 10 dias.
4. `PROGRESS.md`: onde parou e lacunas. Lacuna vira exercício na segunda seguinte.
5. Criar o arquivo de amanhã.
6. No último dia de uma etapa, dizer o que ele já consegue fazer sozinho e o que vem agora.
7. Commit e push só se ele pedir.
