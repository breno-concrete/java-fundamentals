---
name: anki-flashcards
description: Gera poucos flashcards conceituais (6 a 8 por sessão, no máximo) num arquivo .txt pronto para importar no Anki, só com os conceitos centrais da teoria e o padrão do LeetCode. Use quando Breno pedir "flashcards", "cards", "anki", "gera os cards da sessão", "revisão espaçada" ou "transforma isso em card", mesmo sem essas palavras exatas, desde que o pedido seja transformar o que foi estudado em cards.
---

# Flashcards Anki da sessão

Objetivo: **poucos cards que valem a revisão**, num arquivo que o Anki importa direto, sem configurar nada. Não é cobrir tudo o que apareceu na sessão.

## Quanto e de onde (regra do Breno, 15/dez/2026)

Antes, a skill gerava ~30 cards por sessão, a maioria inútil. Agora:

- **Teto: 6 a 8 cards por sessão.** Menos é melhor. Se passou de 8, corte o mais fraco.
- **Hora 1 (teoria): 3 a 5 cards**, só os conceitos centrais da aula. Exemplo, sessão de exceções: checked, unchecked, `throw` vs `throws`, o que torna uma exceção que você cria checked ou unchecked. Só isso.
- **Hora 2 (prática): nenhum card.** A prática repete a teoria, que já virou card. Exceção, só em caso extremo: um conceito que **só** apareceu na prática e é importante, ou um erro que já se repetiu em outras sessões.
- **Hora 3 (LeetCode): 1 a 3 cards, sobre o padrão, não sobre o problema.** Na primeira vez que um padrão aparece: um card de **definição** (o que é a técnica) e um de **lógica** (o esqueleto do código, ex.: o `for` com o `while` dentro, com o estado inicial). Depois, só a **variação nova** do padrão (ex.: menor janela vs maior janela) e uma **estrutura de dados nova**, se houver. Nunca caso isolado de um problema (ex.: "por que o #209 só funciona com positivos"), bug, nome de teste ou detalhe de complexidade já coberto.
- **Nunca vira card:** passo a passo de exercício, nome de teste, bug de digitação, detalhe de API que o IDE resolve, coisa que já tem card (confira com `grep -rih "<termo>" flashcards/`).

## Idioma: tudo em português

Pergunta, resposta, cloze, campo extra e tags: **sempre em português**, mesmo que a fonte (livro, doc, ROADMAP) esteja em inglês. Traduza.

- Fica como está só o que é **nome de código**: classes, métodos, palavras-chave, APIs (`HashMap`, `equals`, `record`, `Optional`), sempre em `<code>`.
- Jargão técnico vai em português, com o termo em inglês entre parênteses na primeira vez no card: "fator de carga (*load factor*)", "balde (*bucket*)", "imutabilidade".
- Nome de problema do LeetCode fica no original ("Two Sum"); o resto do card, em português.
- Nome de baralho segue o que já existe no Anki do Breno (ver abaixo), mesmo quando está em inglês (`DSA::Linked Lists`).

## Baralhos: use os do Breno

[decks.md](decks.md) tem a árvore de baralhos que Breno já usa e uma tabela de qual assunto cai em qual. **Leia antes de escrever os cards.**

- Cada card vai para o baralho existente que melhor encaixa, no nível mais específico (`JAVA::Collection`, não `JAVA`).
- **Só crie baralho novo** se nenhum existente servir. Crie como subbaralho do pai mais próximo, no mesmo estilo dos irmãos (ex.: `JAVA::JVM`, `JAVA::Exceções`); assunto sem pai nenhum vira baralho de topo. O Anki cria o baralho sozinho na importação.
- Todo baralho novo: anote em `decks.md` (seção "Criados pela skill") e avise Breno na entrega.

## Passo 1: escolher (antes de escrever)

1. Liste os **conceitos centrais da hora 1** (o que a aula ensinou, não os detalhes). Fique com 3 a 5.
2. Liste o **padrão do LeetCode** e, se houver, a **estrutura de dados nova**. Fique com 1 a 2.
3. Olhe a prática só para o caso extremo (ver acima). Normalmente, zero.
4. Rode `grep -rih "<termo>" flashcards/` para cada escolhido. Já tem card? Descarte, a não ser que a sessão trouxe um ângulo realmente novo.
5. Total acima de 8? Corte.

## Passo 2: escrever os cards

1. **Um fato por card.** Contraste ("X vs Y") conta como um fato quando a pergunta é a diferença.
2. **Resposta curta:** até ~20 palavras, ou 1–3 linhas de código.
3. **Pergunta conceitual:** *por quê*, *quando usar*, *o que acontece se*, *diferença entre*. Nada de decoreba.
4. **Sem ambiguidade:** dê contexto na frente quando precisar ("Em Java, …").
5. **Palavras da sessão:** use a formulação que funcionou na aula (ex.: "de quem é a culpa?").
6. **Código mínimo:** só o trecho que mostra o conceito, em `<code>`.

## Passo 3: gerar o arquivo

- Caminho: `flashcards/AAAA-MM-DD-<tema-curto>.txt`.
- Formato: copie o cabeçalho de [template.txt](template.txt). Separador é **TAB**. Uma linha por card.
- Colunas: `guid` ⇥ `baralho` ⇥ `frente` ⇥ `verso` ⇥ `tags`.
- **guid** estável e único: `wNN-<conceito>-NN` (ex.: `w06-checked-01`). Reimportar o mesmo guid **atualiza** o card em vez de duplicar.
- **tags** em português, separadas por espaço, sem espaço dentro: `semana06 excecoes`.
- HTML ligado: quebra de linha é `<br>`, código é `<code>…</code>`, negrito `<b>`. Escape `<` e `>` dentro de código como `&lt;` `&gt;`.
- **Proibido** TAB ou quebra de linha real dentro de um campo.
- Cloze só se for mesmo o melhor formato, num segundo arquivo `…-cloze.txt` com `#notetype:Cloze`; conta no teto de 8.

Valide: `awk -F'\t' '!/^#/ && NF!=5 {print FILENAME": linha "NR" tem "NF" colunas"}' flashcards/<arquivo>.txt` não pode imprimir nada.

## Passo 4: entregar

Mostre a Breno os cards em tabela (frente, verso, baralho) para ele revisar antes de importar, diga o caminho do arquivo, os baralhos novos e como importar:

> Anki → Arquivo → Importar → escolha o `.txt`. O cabeçalho já define separador, tipo de nota, coluna de baralho, guid e tags. Se o Anki estiver em português e não achar o tipo "Basic", escolha **Básico** na tela de importação.

## Exemplo (sessão de exceções + #209, 15/dez/2026: 5 cards)

```
w06-unchecked-01	JAVA::Exceções	Quando uma exceção deve ser unchecked?	Quando a culpa é de quem chamou (bug, contrato violado). O compilador não obriga a tratar.	semana06 excecoes
w06-checked-01	JAVA::Exceções	Quando uma exceção deve ser checked?	Quando a culpa é de algo fora do programa e quem chama pode reagir. O compilador obriga a tratar ou declarar.	semana06 excecoes
w06-throw-throws-01	JAVA::Exceções	Diferença entre <code>throw</code> e <code>throws</code>?	<code>throw</code> lança agora, no corpo. <code>throws</code> avisa na assinatura que o método pode lançar.	semana06 excecoes
w06-criar-excecao-01	JAVA::Exceções	Ao criar sua exceção, o que a torna checked ou unchecked?	A classe mãe: <code>extends Exception</code> é checked; <code>extends RuntimeException</code> é unchecked.	semana06 excecoes
w06-menor-janela-01	DSA::ARRAYS	Janela deslizante para a <b>menor</b> janela válida: quando encolher e onde registrar a resposta?	Encolhe <b>enquanto válida</b> e registra dentro do <code>while</code>, antes de cada encolhida.	semana06 sliding-window
```
