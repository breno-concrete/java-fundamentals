# Baralhos do Breno no Anki

Transcrito do print dos baralhos (`img.png`, 2026-10-20). Os nomes devem ser usados **exatamente** assim (maiúsculas, espaços), com `::` separando os níveis.
Quando a skill criar um baralho novo, acrescente-o aqui na seção "Criados pela skill".

## Existentes

```
DOCKER
DSA
DSA::ARRAYS
DSA::EDA
DSA::Linked Lists
DSA::Search
DSA::Sort
DSA::Stack and Queue
DSA::Trees
Frontend
Frontend::ReactJS
JAVA
JAVA::Arquitetura
JAVA::Classes
JAVA::Collection
JAVA::Generics
JAVA::Lambda
JAVA::OO
JAVA::Quarkus
JAVA::Quarkus::Panache
JAVA::SPRING
MD2
SQL
System Design
System Design::Clean Architecture
Testes de Software
```

## Onde cada assunto do ROADMAP costuma cair

| Assunto | Baralho |
|---|---|
| equals/hashCode, contratos de `Object`, encapsulamento, herança vs composição | `JAVA::OO` |
| records, enums, imutabilidade, classes aninhadas, construtores | `JAVA::Classes` |
| `HashMap`, `ArrayList`, `TreeMap`, custos das coleções na API do Java | `JAVA::Collection` |
| generics, wildcards, PECS | `JAVA::Generics` |
| lambdas, streams, `Optional` funcional | `JAVA::Lambda` |
| Spring (IoC, AOP, transações, MVC, Security), JPA/Hibernate | `JAVA::SPRING` |
| padrões de projeto, SOLID, coesão/acoplamento | `JAVA::Arquitetura` |
| estrutura de dados implementada à mão (hash map próprio, array dinâmico) | `DSA::EDA` |
| LeetCode de arrays e hashing, two pointers, sliding window | `DSA::ARRAYS` |
| LeetCode de pilha/fila, listas, árvores, busca, ordenação | subdeck correspondente de `DSA` |
| SQL, modelagem, índices, transações, isolamento | `SQL` |
| Docker, Compose, imagens | `DOCKER` |
| JUnit, Mockito, estratégia de testes | `Testes de Software` |
| arquitetura hexagonal, Clean Architecture | `System Design::Clean Architecture` |
| escala, cache, filas, entrevistas de system design | `System Design` |

## Criados pela skill

Assuntos sem baralho que sirva (ex.: memória da JVM e GC, exceções, sistemas operacionais, concorrência, redes, CI/CD, IA aplicada).

```
JAVA::JVM          (2026-11-06: stack vs heap; depois GC e afins)
JAVA::Exceções     (2026-12-15: checked, unchecked, throw/throws)
```
