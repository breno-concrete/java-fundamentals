# Week 06 — Recuperação: exceções, generics, imutabilidade

## O que estudei
- Dom 13/dez: sem estudo. Seg 14/dez: decisão de fazer o atraso primeiro (tabela "Recuperação" no `ROADMAP.md`). O dia de 14/dez começou às 17:30, parou no relembrar e terminou em ter 15/dez de manhã (05:45–08:05)
- Exceções (14–15/dez), *Effective Java* Items 70, 71, 72 e 76
  - Exceção é um objeto que diz "deu errado, e foi isso". `throw` corta o método na hora; a exceção sobe pela pilha de chamadas até um `try/catch`; sem ninguém, o programa para e imprime o *stack trace* (lê de cima para baixo: tipo, mensagem, onde nasceu, quem chamou)
  - Árvore: `Throwable` → `Error` (da JVM, não se trata nem se cria) e `Exception` → `RuntimeException` (unchecked) e as outras (checked)
  - **De quem é a culpa?** De quem chamou (bug, violação do contrato): unchecked, o compilador não cobra. De algo fora do programa (arquivo, rede, saldo) e quem chama tem uma reação razoável: checked, o compilador obriga a tratar ou declarar. Na dúvida, unchecked (Item 70)
  - Checked ou unchecked depende só da classe mãe: `extends Exception` é checked, `extends RuntimeException` é unchecked. Não existe palavra `checked`
  - `throw` lança (no corpo); `throws` avisa (na assinatura). Quem lança uma checked e não trata também precisa do `throws`, não só quem chama
  - Escolher a exceção: o valor passado é inválido → `IllegalArgumentException`; o objeto não aceita isso agora → `IllegalStateException`; o índice passado está fora da faixa → `IndexOutOfBoundsException`. Usar as do Java antes de criar uma (Item 72)
  - Custo do checked (Item 71): todo chamador paga (`throws` ou `try/catch`), até quem nunca vai cair no caso. Só vale se quem chama não consegue evitar o problema e consegue fazer algo útil. Pilha cheia: quem chama evita olhando `size()`, então é unchecked
  - Operação que falhou deve deixar o objeto como estava (*failure atomicity*, Item 76): checar antes de mudar
- Testes de exceção
  - `assertThrows(Tipo.class, () -> codigo)`: passa só se o código lançar aquele tipo; devolve a exceção para conferir a mensagem. A lambda é necessária porque a chamada direta estouraria antes do `assertThrows`
  - A lambda vira um `Executable`, cujo `execute()` declara `throws Throwable`: por isso uma checked dentro da lambda compila e fora dela não
  - Em teste, checked se declara (`void teste() throws X`), não se trata: um `catch` vazio engole o bug. JUnit já transforma exceção que escapa em falha
  - `stack::pop` (*method reference*) é o mesmo que `() -> stack.pop()`
  - O teste da pilha cheia enche **exatamente** até a capacidade: pega o erro de trocar `==` por `>`
- Prática (15/dez), em `dev.breno.labs.week05`: `BoundedStack(int capacity)`, `push` cheio lança `IllegalStateException`, capacidade 0 ou negativa lança `IllegalArgumentException`, `pop`/`peek` vazios lançam `IllegalStateException` (antes caíam em `remove(-1)` → `IndexOutOfBoundsException`, mensagem sobre um índice que ninguém passou). Experimento com `StackFullException extends Exception`, depois revertido
- Algoritmos (15/dez)
  - Espaço do #3: o set guarda só caracteres distintos, então é O(min(n, k)), k o tamanho do alfabeto; com alfabeto fixo, O(1)
  - Menor janela: encolher **enquanto válida** e registrar **dentro** do `while`, antes de cada encolhida (na maior janela, encolhe enquanto inválida e registra depois). Exemplo: menor substring com 'a', 'b' e 'c'
  - `Integer.MAX_VALUE` como "ainda sem resposta"; no fim, `best == Integer.MAX_VALUE ? 0 : best`
  - #209 Minimum Size Subarray Sum sozinho: soma da janela, encolhe enquanto `sum >= target`

## Consigo explicar sem consultar (perguntas do diagnóstico)
- [x] Por que a composição impede o `addFirst` *14/dez: não entendeu a pergunta e chutou que conseguia; explicado (lista `private`, só os métodos públicos que eu escolhi).* Revisar.
- [x] Culpa de quem chamou → unchecked *15/dez: certo sozinho.*
- [ ] Qual exceção para a pilha cheia *15/dez: escolheu `IndexOutOfBoundsException`; é `IllegalStateException` (é o estado, não um índice).*
- [x] Onde o compilador cobra uma checked *15/dez: previu `push` e os testes; o 1º erro foi no próprio `push`. Viu sozinho que só os `push` fora da lambda quebram.*
- [ ] Quando vale a pena uma checked *15/dez: não entendeu "valeu a pena?"; explicado custo vs benefício.*
- [ ] Por que o `while` dentro do `for` é O(n) *15/dez: "o while roda no máximo N vezes"; certo se for no total, faltou dizer "no total" e o porquê (`left` só anda para frente).*
- [x] Tempo e espaço do #3 *15/dez: tempo certo; espaço O(n) como teto, o preciso é O(min(n, k)).*

## Errei na página em branco
- (prática, 15/dez) Mensagens copiadas do exemplo: `"queue is full."` numa pilha
- (prática, 15/dez) Nome `popOnEmptyQueue` para um teste que também testa `peek`
- (#209, 15/dez) Devolvia `Integer.MAX_VALUE` quando nenhuma janela chega no alvo; os 2 testes tinham resposta e não pegavam (o exemplo 3 do enunciado pegava). Mesma lacuna de 24/nov: teste que passa sem a funcionalidade

## Dúvidas para levar ao tutor (IA)
- ~~Por que preciso de `extends Exception`? Não é só uma checked nova?~~ *Respondida em 15/dez: é o `extends Exception` que a torna checked.*
- ~~Tenho que fazer `try/catch` em todo teste?~~ *Respondida em 15/dez: não, `throws` no método de teste.*
- ~~Flashcards: muito lixo (~30 por sessão).~~ *Resolvido em 15/dez: teto de 6 a 8 por sessão; 3 a 5 da teoria, nada da prática (só caso extremo), 1 a 2 do padrão do LeetCode. Skill atualizada; 5 cards desta sessão em `flashcards/2026-12-15-excecoes-e-menor-janela.txt`.*
