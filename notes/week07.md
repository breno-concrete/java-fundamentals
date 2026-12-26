# Week 07 — Recuperação, parte 2 (imutabilidade, records)

## O que estudei
- 26/dez: `toArray()` e `ClassCastException` (o array lembra o tipo com que nasceu; o cast não converte; dentro do genérico o `(T[])` não checa nada, estoura no chamador). Record que se valida (`Discount`) e `TimeWindow` com `overlaps`, 6 testes. #125 D+3, #209 D+10 e #121 D+10.
- 24/dez (feriado): type erasure. O que o apagamento tira em execução; por que `new T[10]` não compila (o array lembra o tipo, o `T` não existe); `instanceof List<?>` compila e `List<String>` não; duas sobrecargas com o mesmo tipo apagado batem (`List` e `Set` não). 3 exercícios com teste (`isList`, `kind` com as duas sobrecargas, `ArrayStoreException`). #121 D+3 (dois ponteiros) e #3 D+10 do zero.
- 23/dez: encapsulamento (esconder o estado, sem `setter` que quebra a regra), programar para a interface (`List` na declaração, `ArrayList` só no `new`), uma informação num lugar só. `Item` (record com regra) e `Cart` (getter imutável, total calculado da lista), 3 testes. #424 D+3 sozinho. Dois ponteiros nas pontas (`reverse` de `char[]`) e #125 Valid Palindrome.
- 22/dez: PECS (recall), imutabilidade e cópia defensiva, records e construtor compacto. `Person(String, List<String>)` como record, 2 testes verdes.

## Consigo explicar sem consultar (perguntas do diagnóstico)
- [ ] Onde estoura o `ClassCastException` do `(T[])` *26/dez: disse linha A (dentro do método); com o código apagado, depois acertou que o array nasce `Object[]` e o chamador pede `Integer[]`.*
- [x] Quando duas janelas não se sobrepõem *26/dez: "uma termina antes de a outra começar", sozinho.*
- [x] Por que `final` numa `List` não torna a classe imutável *22/dez: "aponta para a mesma lista"; ajustado: o campo aponta para o objeto lista, não para a variável.*
- [x] As duas metades da imutabilidade com lista *22/dez: copiar para dentro; devolver lista que não muda. O 2º teste ficou verde de início; quebrou o código de propósito e viu os dois vermelhos.*
- [ ] Por que no construtor compacto não se escreve `this.campo = ...` *22/dez: "já vem nos argumentos"; o record atribui os campos depois do corpo.*
- [x] Teste do getter: "ataque" no objeto que sai *23/dez: não via como testar com um getter; com o exemplo do `Team`, escreveu certo (`assertThrows` no `add` da lista devolvida).*
- [ ] Tempo e espaço do #125 *23/dez: tempo O(n) certo ("2n = O(n)"); espaço não respondeu (as duas strings novas são O(n); com ponteiros pulando, O(1)).*
- [x] Por que `Box<String>` e `Box<Integer>` têm a mesma classe em execução *24/dez: "em execução os genéricos não existem"; certo sozinho.*
- [x] `List` e `Set` com o mesmo parâmetro não batem *24/dez: "apagam para tipos diferentes"; certo sozinho.*
- [ ] Por que o `toArray()` do `DynamicArray<T>` dá `ClassCastException` no chamador *24/dez: disse "a JVM não consegue confirmar" (ela confere, e falha); explicação em português ainda ficou confusa. Revisar em 25/dez com exemplo mais fácil.*
- [ ] PECS: `super` inclui os pais (`Number`, `Object`) *22/dez: errou `extends` ("`super` não inclui `Number`"). Entendeu que sobe a árvore.*

## Errei na página em branco
- (`TimeWindow`, 26/dez) `overlaps` listando os jeitos de se sobrepor: janelas iguais davam `false`; os 3 testes esperavam `true`. Depois, encostadas davam `true` num dos lados. Sobraram o segundo `if` do construtor (nunca roda) e o teste das encostadas na ordem trocada
- (#125, 26/dez) laço de fora sem andar os ponteiros (não terminava); laços de dentro saindo da string com `".,"`; `toLowerCase()` da string inteira com espaço dito O(1)
- (#209, 26/dez) `>` e depois `==` onde o enunciado diz "pelo menos" (`>=`)
- (#3 D+10, 24/dez) `List<Character>.remove(s.charAt(left))`: o `char` virou índice (`remove(int)`), `IndexOutOfBoundsException` nos 3 testes. Não achou sozinho; com `Set` o erro não existe. Sobrecarga escolhida pelo tipo declarado (lacuna de 09/dez de novo)
- (prática, 24/dez) Exercício 2 da 1ª vez: `kind(Object)` devolvendo o nome da classe, que passava sem as sobrecargas (teste que passa sem a funcionalidade); refeito com `kind(List<String>)` e `kind(Set<String>)`. Faltou o 2º teste do array (`"hello"` sem exceção) e sobrou o campo `erase` sem uso
- (#125, 23/dez) 1ª versão sem limpar a frase: os testes usavam texto já limpo e passavam sem a funcionalidade (lacuna de 24/nov de novo). Só ficou vermelho com o texto do LeetCode. Não sabia usar regex: ensinado `[^a-z0-9]` e `Character.isLetterOrDigit`
- (prática, 23/dez) `totalInCent` guardado à parte, que pode discordar da lista; import `HTMLEditorKit` do IDE sem uso; faltou o `}` da classe depois do conserto
- (prática, 22/dez) Nome de teste com typo (`DoesNote`) e o pacote `week7` em vez de `week07` (renomeou depois)

## Dúvidas para levar ao tutor (IA)
- ~~Como testar um getter que devolve lista?~~ *Respondida em 23/dez: pega a lista do getter e tenta mudá-la; `assertThrows` no `add`. O `add` do `Cart` e o `add` da lista devolvida são coisas diferentes.*
- ~~Como funciona regex?~~ *Respondida em 23/dez: `[^a-z0-9]` é "tudo que não está nesse conjunto"; `replaceAll(..., "")` remove.*
- Por que o `toArray()` quebra com `ClassCastException`? *Pedido de 24/dez: ficou confuso, voltar com um exemplo mais fácil em 25/dez.*
