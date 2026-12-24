# Week 07 — Recuperação, parte 2 (imutabilidade, records)

## O que estudei
- 22/dez: PECS (recall), imutabilidade e cópia defensiva, records e construtor compacto. `Person(String, List<String>)` como record, 2 testes verdes.

## Consigo explicar sem consultar (perguntas do diagnóstico)
- [x] Por que `final` numa `List` não torna a classe imutável *22/dez: "aponta para a mesma lista"; ajustado: o campo aponta para o objeto lista, não para a variável.*
- [x] As duas metades da imutabilidade com lista *22/dez: copiar para dentro; devolver lista que não muda. O 2º teste ficou verde de início; quebrou o código de propósito e viu os dois vermelhos.*
- [ ] Por que no construtor compacto não se escreve `this.campo = ...` *22/dez: "já vem nos argumentos"; o record atribui os campos depois do corpo.*
- [ ] PECS: `super` inclui os pais (`Number`, `Object`) *22/dez: errou `extends` ("`super` não inclui `Number`"). Entendeu que sobe a árvore.*

## Errei na página em branco
- (prática, 22/dez) Nome de teste com typo (`DoesNote`) e o pacote `week7` em vez de `week07` (renomeou depois)

## Dúvidas para levar ao tutor (IA)
-
