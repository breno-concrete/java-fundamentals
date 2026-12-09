# Week 05 — Orientação a objetos, enums e exceções

## O que estudei
- Dom 06 e seg 07/dez: sem estudo (pausa). Volta em ter 08/dez, seguindo a linha do dia (opção A: o que ficou para trás se decide em 26/dez)
- Polimorfismo (08/dez)
  - Interface é o contrato (a "tomada"): o `TreeSet` só sabe que o comparador tem `compare(a, b)`; não sabe a classe nem o corpo
  - **O tipo da variável decide o que compila; o objeto decide o que roda.** Na chamada, a JVM olha a classe do objeto (*dynamic dispatch*)
  - Sobrescrita (*override*): mesma assinatura, a JVM escolhe em tempo de execução pelo objeto
  - Sobrecarga (*overload*): parâmetros diferentes, o compilador escolhe pelo tipo declarado da variável (`Object o = "hi"; print(o)` → `print(Object)`)
  - Armadilha: `equals(Person)` é sobrecarga; o `HashSet` chama `equals(Object)`, que continua comparando referência. `@Override` pega
  - Exemplo `Discount` + `Checkout`: sem `if` nem `instanceof`; desconto novo = classe nova + teste novo, nada editado (aberto/fechado). Programar para a interface: `Discount d = new PercentDiscount(10)`
  - `if` por tipo ainda serve quando os casos são poucos e não vão crescer
- Prática (08/dez), em `dev.breno.labs.week05`: `Shape` (`getArea()`), `Circle`, `Rectangle`, `Square`, `AreaCalculator.totalArea(List<Shape>)`. 4/4 verdes
  - A interface tem só o comportamento comum; nenhum atributo é comum a todas as formas. Os dados entram pelo construtor e ficam em campos `private final`
  - Parâmetro com o nome de um campo cobre o campo (*shadowing*)
  - `assertEquals(esperado, real, 0.0001)`: com `double`, a tolerância ignora o ruído (`0.1 + 0.2 = 0.30000000000000004`) e pega o erro de verdade. O esperado vem da conta à mão
  - `for (Shape shape : shapes)` quando o índice só serve para `get(i)`
- Sliding window (08/dez)
  - Two pointers: um índice em cada ponta. Janela: os dois começam no início e andam para a direita. Tamanho = `right - left + 1`
  - Janela fixa: soma o que entra, subtrai o que sai
  - Janela variável: expandir → enquanto inválida, encolher → registrar. A pergunta: o que guardar sobre a janela para saber se é válida?
  - O(n) mesmo com `while` dentro do `for`: `left` nunca volta, anda no máximo n vezes **no total**
- LeetCode #3 Longest Substring Without Repeating Characters (08/dez): sozinho em ~22 min, `Set` dos caracteres da janela, 4/4 verdes

## Consigo explicar sem consultar (perguntas do diagnóstico)
- [x] Quem decide o código que roda numa chamada por interface *08/dez: "o objeto guardado", certo sozinho.*
- [x] Sobrecarga com `Object o = "hi"` *08/dez: previsão certa, com o porquê.*
- [ ] O que vai numa interface e o que vai na classe *08/dez: pôs `radius` como parâmetro de `getArea` na interface; entendeu com "nenhum atributo é comum".*
- [ ] Por que a janela deslizante é O(n) *08/dez: disse "`left` anda no máximo uma vez"; é no máximo n vezes no total.*
- [ ] Tempo e espaço do #3 *08/dez: não deu tempo; é a primeira pergunta da hora 3 de 09/dez.*

## Errei na página em branco
- (prática, 08/dez) `new Shape(2)`: tentou instanciar a interface
- (prática, 08/dez) `shape.getArea` sem `()`
- (prática, 08/dez) `getArea(double radius)` na interface e na classe: o parâmetro sombreava o campo; o teste passava só porque usou 2 nos dois lugares
- (prática, 08/dez) Teste do `Square` só da área: faltou pôr o `Square` dentro do `totalArea`, que era o ponto da etapa

## Dúvidas para levar ao tutor (IA)
- ~~Volto para onde parei ou sigo o cronograma?~~ *Respondida em 08/dez: segue a linha do dia; o que ficou para trás se decide no fechamento da etapa Java (26/dez).*
