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
- Generics: classes (16/dez), *Effective Java* Items 26 e 29
  - `new T[10]` não compila: os genéricos só existem na compilação (apagamento, *erasure*: `T` vira `Object`), e o array guarda o próprio tipo em execução e checa cada escrita (`ArrayStoreException`). Para criar `T[]` a JVM precisaria do tipo real de `T`, que foi apagado
  - O `ArrayList<E>` guarda num `Object[]` e faz `(E)` na saída
  - Sem genéricos (antes do Java 5): tudo entra como `Object`, o cast é manual e o erro (`ClassCastException`) aparece longe do bug, em execução. Com `<T>` o compilador checa cada `add`: o erro vai para a compilação
  - Parâmetro de tipo (`<T>` na declaração) vs argumento de tipo (`String` em `List<String>`); `<>` (diamante) deixa o compilador inferir
  - Cast escondido: depois do apagamento o `get` devolve `Object`; o compilador escreve o `(String)` no bytecode, e é seguro porque ele checou a entrada
  - Tipo cru (*raw type*, `List` sem `<...>`): existe só por compatibilidade; desliga a checagem (só aviso) e deixa entrar o tipo errado, que estoura no cast escondido. `List` aceita uma `List<String>`; `List<Object>` não (erro de compilação). Exceções: `List.class` e `instanceof Set`
  - Item 29: `Object[]` + `(T)` na saída. O `(T)` dá aviso *unchecked* porque, apagado, não checa nada em execução. É seguro se a única entrada aceita `T`: `@SuppressWarnings("unchecked")` no menor escopo (a variável local), com comentário dizendo por quê. Não muda nada em execução
  - Constante: `private static final int INITIAL_CAPACITY = 4` (`static`: uma por classe; `final`: não muda; nome em maiúsculas). Sem número mágico
  - `Arrays.copyOf(array, novoTamanho)`: copia para um array maior, o resto fica com o padrão (`null`)
- Prática (16/dez), em `dev.breno.labs.week06`: `DynamicArray<T>` com `Object[]`, capacidade inicial 4 e dobra num caminho só (começar em 0 exigia o `if` da semana 2, porque 0 × 2 = 0). 5/5 verdes, testado com `String` e `Integer`. Teste de crescimento com 5 elementos (capacidade + 1). `get` fora da faixa: `IndexOutOfBoundsException`, escolhida sozinho com o porquê. O erro do compilador num comentário: `incompatible types: int cannot be converted to java.lang.String`
- `assertThrows(X.class, …)` também passa com subclasse de `X`: `array[-1]` já lança `ArrayIndexOutOfBoundsException`, que estende `IndexOutOfBoundsException`, então o teste do `-1` ficava verde sem a guarda. O teste que vale é o `get(1)` com 1 elemento: `array[1]` existe e é `null`, nada lança sem a guarda
- Algoritmos (16/dez)
  - Padrão "melhor até aqui" (*best so far*): quando a resposta depende do melhor elemento **antes** da posição, guarda ele numa variável; uma passada, O(n) tempo, O(1) espaço. Ordem no laço: usa o passado, depois atualiza. Exemplo: maior queda de temperatura (máximo à esquerda menos o dia atual)
  - #121 Best Time to Buy and Sell Stock sozinho: menor preço até aqui
  - O tempo do LeetCode (1 ms) é ruído; `Math.max`/`Math.min` são intrínsecos do JIT (viram a mesma instrução do ternário). Legibilidade primeiro
- Generics: métodos e tipos limitados (17/dez), Item 30
  - Método genérico: o `<T>` se declara antes do tipo de retorno (`static <T> T first(List<T> list)`) e vale só ali; é inferido pelos argumentos em cada chamada
  - `<T>` puro só garante o que existe em `Object`, então `compareTo` não compila. `<T extends Comparable<T>>` limita o `T` (o `extends` vale para interface); no apagamento `T` vira `Comparable`
  - `T` só aceita tipo de referência: `swap(new int[]{1, 2}, 0, 1)` não compila
  - `List.of()` sem elementos vira `List<Object>` e não cumpre o limite; dizer o tipo (`List.<Integer>of()` ou variável tipada)
  - Classe utilitária: só métodos `static` (`Math`, `Collections`)
- Prática (17/dez): `GenericUtils.max` em `week06`, testado com `Integer`, `String` e `Version` (de `week03`, que já existia), maior no meio. Lista vazia: `NoSuchElementException`, explícita
- Algoritmos (17/dez): padrão no #1004 (no máximo k zeros na janela); #424 não fechado

## Consigo explicar sem consultar (perguntas do diagnóstico)
- [x] Por que a composição impede o `addFirst` *14/dez: não entendeu a pergunta e chutou que conseguia; explicado (lista `private`, só os métodos públicos que eu escolhi).* Revisar.
- [x] Culpa de quem chamou → unchecked *15/dez: certo sozinho.*
- [ ] Qual exceção para a pilha cheia *15/dez: escolheu `IndexOutOfBoundsException`; é `IllegalStateException` (é o estado, não um índice).*
- [x] Onde o compilador cobra uma checked *15/dez: previu `push` e os testes; o 1º erro foi no próprio `push`. Viu sozinho que só os `push` fora da lambda quebram.*
- [ ] Quando vale a pena uma checked *15/dez: não entendeu "valeu a pena?"; explicado custo vs benefício.*
- [ ] Por que o `while` dentro do `for` é O(n) *15/dez: "o while roda no máximo N vezes"; certo se for no total, faltou dizer "no total" e o porquê (`left` só anda para frente).*
- [x] Tempo e espaço do #3 *15/dez: tempo certo; espaço O(n) como teto, o preciso é O(min(n, k)).*
- [x] Por que `new T[10]` não compila *16/dez: "Java não cria array de algo que não sabe o que é": a ideia certa; faltavam os nomes (apagamento; o array checa o tipo em execução).*
- [ ] O que o `ArrayList<E>` usa por dentro *16/dez: "cria um objeto ArrayList na memória"; é um `Object[]` com `(E)` na saída. Explicado.*
- [x] Qual linha falha e quando (`String s = nums.get(0)` com `List<Integer>`) *16/dez: certo sozinho, compilação.*
- [x] Qual declaração barrar no code review (`Map scores = new HashMap()`) *16/dez: certo sozinho, tipo cru.*
- [x] Sem o `@SuppressWarnings`, compila? Muda algo em execução? *16/dez: certo sozinho: compila com aviso, igual em execução.*
- [x] Exceção do `get` fora da faixa *16/dez: `IndexOutOfBoundsException` sozinho, com o porquê ("o mesmo índice funciona depois que o array cresce": não é estado, é o argumento, e é um índice). Item 72.*
- [ ] Por que o cast do `get` é seguro *16/dez: comentou "a classe já faz cast no add"; o `add` não faz cast, só aceita `T`. Corrigido.*
- [x] Tempo e espaço do #121 *16/dez: O(n) "um laço", O(1) "duas variáveis", certos sozinho.*

## Errei na página em branco
- (prática, 15/dez) Mensagens copiadas do exemplo: `"queue is full."` numa pilha
- (prática, 15/dez) Nome `popOnEmptyQueue` para um teste que também testa `peek`
- (#209, 15/dez) Devolvia `Integer.MAX_VALUE` quando nenhuma janela chega no alvo; os 2 testes tinham resposta e não pegavam (o exemplo 3 do enunciado pegava). Mesma lacuna de 24/nov: teste que passa sem a funcionalidade
- (aquecimento, 16/dez) Renomeou `inheritedMethod` para o nome do meu exemplo de estilo (`pushThenPopReturnsLastIn`), que descreve o outro teste; o nome tem que dizer o furo (`inheritedAddFirstBreaksLifo`)
- (prática, 16/dez) `get` checava só `i > size - 1`, sem o `i < 0`; o teste do `-1` passava sem a guarda (subclasse, ver acima). Previu vermelho, deu verde
- (prática, 16/dez) `import java.io.ObjectStreamException` sem uso, posto pelo IDE
- (#121, 16/dez) No if/else, `minPrice = Math.min(minPrice, prices[j])` dentro do `else`, onde o `if` já decidiu que `prices[j]` é o menor
- (17/dez) `import java.awt.*` posto pelo IDE no lugar de `java.util.List`
- (17/dez) Maior sempre numa ponta da lista nos testes do `max`: passava com um `max` errado
- (17/dez) Lista vazia: o teste ficava verde sem regra, por causa do `getFirst()`
- (#424, 17/dez) Contou a letra mantida no lugar das que precisam trocar; testes passaram por coincidência

## Dúvidas para levar ao tutor (IA)
- ~~Por que preciso de `extends Exception`? Não é só uma checked nova?~~ *Respondida em 15/dez: é o `extends Exception` que a torna checked.*
- ~~Tenho que fazer `try/catch` em todo teste?~~ *Respondida em 15/dez: não, `throws` no método de teste.*
- ~~Flashcards: muito lixo (~30 por sessão).~~ *Resolvido em 15/dez: teto de 6 a 8 por sessão; 3 a 5 da teoria, nada da prática (só caso extremo), 1 a 2 do padrão do LeetCode. Skill atualizada; 5 cards desta sessão em `flashcards/2026-12-15-excecoes-e-menor-janela.txt`.*
- ~~Dá para deixar o #121 1 ms mais rápido no LeetCode?~~ *Respondida em 16/dez: o tempo do LeetCode é ruído; `Math.max` é intrínseco do JIT. A única economia real é uma comparação por dia (if/else), sem mudar o Big-O. Legibilidade primeiro.*
- ~~"Explica melhor" a capacidade inicial e o crescimento.~~ *Respondida em 16/dez com a caixa de ovos e o desenho do array a cada `add` (o usuário nunca escolhe a capacidade; começar em 4 deixa "dobra quando cheio" como regra única).*
