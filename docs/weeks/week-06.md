# Week 6: recuperação do atraso (generics, exceções, imutabilidade)

13 a 19/dez/2026 · Etapa 1, Java de verdade · Algoritmos: fim do sliding window, two pointers

**Decidido pelo Breno em 14/dez (férias, 4h por dia):** fazer o atraso de 25/nov a 13/dez antes de seguir a linha do roadmap. A recuperação vai de 14 a 29/dez; a linha da semana 6 do roadmap (`Optional`) recomeça em qua 30/dez, e tudo dali para frente anda ~15 dias. As datas exatas das etapas seguintes se decidem no fechamento da etapa Java. **Desde 17/dez (Breno):** aprender + praticar numa hora só, com o mesmo volume; a 4ª hora é o HUB. Cortados da lista: #283 e #567 (entram só se sobrar tempo num misto de sábado); #128 vai para um misto.

## Metas da semana

- [x] `push` na pilha cheia lança, com teste, e saber dizer por que é unchecked (15/dez)
- [x] `DynamicArray<T>` genérico com crescimento, sem cast no código de quem usa (16/dez)
- [x] Um método genérico com tipo limitado (`<T extends Comparable<T>>`, 17/dez) e um `copy` com wildcard (18/dez)
- [ ] `InMemoryRepository<T, ID>` (passou para a prática de seg 21/dez)
- [ ] #209, #121, #424, #125 e #167 registrados no `TRACKER.md`

## Dia a dia

### dom 13/dez

Não houve.

### seg 14/dez

Começou às 17:30 e parou no relembrar. Terminou em ter 15/dez de manhã.

- [x] Aprender + praticar (2h): Exceções checked e unchecked (Item 70); testar caminhos de falha no `BoundedStack` (pilha cheia, capacidade inválida, pilha vazia). 4/4 verdes, mais o experimento com uma checked (revertido)
- [x] Algoritmos (1h): tempo e espaço do #3, padrão da menor janela, #209 (sozinho; bug do caso sem resposta apontado na revisão)
- [ ] Projeto (1h)

### ter 15/dez

Usado para terminar o dia 14 (05:45–08:05). A recuperação anda um dia até sábado; o sábado vira o dia de erasure (house rule 4: corta o "Construir", nunca o conceito), e o `InMemoryRepository<T, ID>` vira a prática de seg 21/dez.

### qua 16/dez

Começou às 05:38, adiantado: horas 1 e 2 terminaram 40 e 13 min antes.

- [x] Aprender + praticar (2h): Generics: classes, `DynamicArray<T>` com crescimento num caminho só. 5/5 verdes; `IndexOutOfBoundsException` escolhida sozinho com o porquê
- [x] Algoritmos (1h): #121, sozinho em ~25 min
- [ ] Projeto (1h)

### qui 17/dez

- [x] Aprender + praticar (1h): Generics: métodos e tipos limitados. `GenericUtils.max` verde
- [ ] Algoritmos (1h): #424 (não fechou; segue em 18/dez)
- [ ] Projeto (1h)
- [ ] HUB (1h)

### sex 18/dez

- [x] Aprender + praticar (1h): Wildcards: `? extends` e `? super` (PECS). `copy` verde
- [x] Algoritmos (1h): #424 fechado (com ajuda) e D+3 do #209; o #125 foi para sábado
- [ ] Projeto (1h)
- [ ] HUB (1h)

### sáb 19/dez

Não houve (nem dom 20 e seg 21/dez). Erasure vai para os feriados (24 e 25/dez); o `InMemoryRepository<T, ID>` sai. Ver `docs/days/2026-12-22.md`.

- [ ] Aprender + praticar (1h): Type erasure e seus limites
- [ ] Algoritmos (1h): #125, #167 e revisões (#3 D+10, #121 D+3)
- [ ] Carreira (1h)
- [ ] HUB (1h)

## Próxima semana (recuperação, parte 2)

Imutabilidade e cópia defensiva, records e value objects, encapsulamento e interfaces, `TimeWindow` imutável. A prática de seg 21/dez passa a ser o `InMemoryRepository<T, ID>` com um `copy` que só compila com o wildcard certo. Depois, até ter 29/dez: enums com comportamento e exceções de domínio. Algoritmos: #11, #15, #347, #238, #20.
