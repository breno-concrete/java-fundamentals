---
name: anki-flashcards
description: Gera poucos flashcards conceituais (6 a 8 por sessão, no máximo) num arquivo .txt e já envia para o Anki pelo AnkiConnect, só com os conceitos centrais da teoria e o padrão do LeetCode. Também limpa (poda) os baralhos dele com critério. Use quando Breno pedir "flashcards", "cards", "anki", "gera os cards da sessão", "revisão espaçada", "transforma isso em card" ou "limpa/apaga os cards inúteis", mesmo sem essas palavras exatas.
---

# Flashcards Anki da sessão

Objetivo: **poucos cards que valem a revisão**, gravados num arquivo do repo e enviados direto para o Anki dele. Não é cobrir tudo o que apareceu na sessão.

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
- **guid** estável e único: `wNN-<conceito>-NN` (ex.: `w06-checked-01`). É a identidade do card: o script do passo 4 grava como tag `repo-id::<guid>` e, por ela, atualiza em vez de duplicar.
- **tags** em português, separadas por espaço, sem espaço dentro: `semana06 excecoes`.
- HTML ligado: quebra de linha é `<br>`, código é `<code>…</code>`, negrito `<b>`. Escape `<` e `>` dentro de código como `&lt;` `&gt;`.
- **Proibido** TAB ou quebra de linha real dentro de um campo.
- Cloze só se for mesmo o melhor formato, num segundo arquivo `…-cloze.txt` com `#notetype:Cloze`; conta no teto de 8. O script só envia o tipo básico: cloze vai pela importação manual (Anki → Arquivo → Importar).

Valide: `awk -F'\t' '!/^#/ && NF!=5 {print FILENAME": linha "NR" tem "NF" colunas"}' flashcards/<arquivo>.txt` não pode imprimir nada.

## Passo 4: enviar para o Anki e entregar

O AnkiConnect está instalado no Anki do Breno (16/dez/2026). Envie os cards **sem pedir**:

```bash
python .claude/skills/anki-flashcards/anki_sync.py flashcards/<arquivo>.txt
```

- O script marca cada nota com a tag `repo-id::<guid>`. Rodar de novo **não duplica**: atualiza frente, verso, baralho e tags. Então, se Breno pedir para mudar um card depois, corrija o `.txt` e rode de novo.
- Cards importados antes do script (sem a tag) são achados pela frente, entre as notas com tag `semana*`, e ganham a tag na primeira rodada.
- `--dry-run` mostra o que seria criado ou atualizado, sem mexer no Anki.
- **Anki fechado** (o script diz "AnkiConnect não respondeu"): avise em uma linha e siga. O arquivo fica no repo; rode o script na próxima vez que o Anki estiver aberto. Não use a importação manual do `.txt` em cards que o script já criou: a importação manual casa pelo guid interno do Anki, e criaria duplicatas.

Depois mostre a Breno os cards em tabela (frente, verso, baralho), o resultado do script ("N criados, M atualizados"), o caminho do arquivo e os baralhos novos. Se ele quiser mudar algum, corrija o `.txt` e rode o script de novo.

## Limpar cards (poda)

Quando Breno pedir para apagar os cards inúteis de um baralho (os do repo ou os que ele fez à mão):

1. **Backup antes de apagar**, sempre: `exportPackage` do baralho com `includeSched: true` em `C:\Users\breno\Documents\anki-backups\AAAA-MM-DD-<baralho>.apkg`. Para desfazer, `importPackage` do backup traz as notas de volta com o histórico, e aí se apaga de novo só o que deve sair.
2. Leia todas as notas (`findNotes` + `notesInfo`) e classifique.
3. **É lixo:**
   - repetido: o mesmo conceito, com a mesma pergunta, já está em outro card (fica o melhor);
   - resposta vazia;
   - do domínio de um projeto (ex.: `Ensaio`);
   - lista para decorar ("as 6 interfaces"), quando cada item já tem card;
   - detalhe de API que a documentação resolve (`@NotBlank`, uma propriedade de config);
   - exemplo solto (`page(0,10)`), curiosidade de versão.
4. **Não é lixo (lição de 16/dez/2026):** card de definição de conceito, "o que é X" ou "por que X existe", mesmo que pareça básico ("O que é uma Collection?", "O que é paginação?"). Breno quer esses. Na dúvida, fica.
5. **Resposta errada:** corrija o verso (`updateNoteFields`) se o conceito vale; apague só se o conceito já tem outro card.
6. Apague (`deleteNotes`; baralho inteiro com `deleteDecks` e `cardsToo: true`) e entregue uma tabela por baralho: quantos saíram e por quê, mais as correções feitas.
7. Se cortar card dos arquivos do repo, apague também a nota no Anki (pela tag `repo-id::<guid>`): tirar a linha do `.txt` não apaga nada no Anki.

## Exemplo (sessão de exceções + #209, 15/dez/2026: 5 cards)

```
w06-unchecked-01	JAVA::Exceções	Quando uma exceção deve ser unchecked?	Quando a culpa é de quem chamou (bug, contrato violado). O compilador não obriga a tratar.	semana06 excecoes
w06-checked-01	JAVA::Exceções	Quando uma exceção deve ser checked?	Quando a culpa é de algo fora do programa e quem chama pode reagir. O compilador obriga a tratar ou declarar.	semana06 excecoes
w06-throw-throws-01	JAVA::Exceções	Diferença entre <code>throw</code> e <code>throws</code>?	<code>throw</code> lança agora, no corpo. <code>throws</code> avisa na assinatura que o método pode lançar.	semana06 excecoes
w06-criar-excecao-01	JAVA::Exceções	Ao criar sua exceção, o que a torna checked ou unchecked?	A classe mãe: <code>extends Exception</code> é checked; <code>extends RuntimeException</code> é unchecked.	semana06 excecoes
w06-menor-janela-01	DSA::ARRAYS	Janela deslizante para a <b>menor</b> janela válida: quando encolher e onde registrar a resposta?	Encolhe <b>enquanto válida</b> e registra dentro do <code>while</code>, antes de cada encolhida.	semana06 sliding-window
```
