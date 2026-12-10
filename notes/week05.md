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
- Herança e composição (09/dez), *Effective Java* Item 18
  - `extends`: herda o que não é `private`; o campo `private` do pai existe no objeto, mas a filha não acessa. Construtor não é herdado: `super(...)` na primeira linha. `super.metodo()` chama a versão do pai
  - `Shape s = new Circle(2)` não tem cast: é *upcast* implícito, muda só o que o compilador deixa chamar
  - O despacho dinâmico vale também dentro do código do pai: o pai chama `deposit`, roda o da filha
  - Classe base frágil: `InstrumentedHashSet` conta 6 no `addAll` de 3, porque o `addAll` herdado de `AbstractCollection` chama `add` (*self-use*). Apagar o override "conserta", mas depende de um detalhe que o `HashSet` não promete
  - Composição e encaminhamento: campo `private final Set<E>`, cada método repassa. O `addAll` do set interno chama o `add` dele, não o nosso. Custo: escrever os métodos; ganho: você escolhe a API e embrulha qualquer `Set`
  - `extends` só quando é "é um" de verdade e o pai é seu ou feito para herança. `java.util.Stack extends Vector` é o erro clássico do JDK
- Prática (09/dez), em `dev.breno.labs.week05`
  - `Square` dentro do `totalArea`: o `AreaCalculator` soma um tipo novo sem mudar uma linha
  - `ShapeDescriber` com `describe(Shape)` e `describe(Circle)`: `Shape s = new Circle(4)` chama `describe(Shape)` (compilador, pelo tipo da variável), e no mesmo teste `s.getArea()` roda o do `Circle` (JVM, pelo objeto)
  - Teste "impressão digital": cada sobrecarga devolve uma `String` diferente para o teste saber qual rodou
  - Pilha (LIFO: `push`, `pop`, `peek`). Invariante: regra que vale sempre para o objeto
  - `ArrayListStack extends ArrayList<String>`: o teste mostra que `addFirst("intruder")` (Java 21) fura a pilha. A API do pai cresce e abre furos novos
  - `BoundedStack` com `private final List<String>` dentro: só 4 métodos públicos; `stack.add(0, "x")` nem compila
  - `add(i, x)` empurra o elemento de `i` para a direita; o fim da lista é o índice `size()`. `remove(size() - 1)` escolhe `remove(int)` por sobrecarga

## Consigo explicar sem consultar (perguntas do diagnóstico)
- [x] Quem decide o código que roda numa chamada por interface *08/dez: "o objeto guardado", certo sozinho.*
- [x] Sobrecarga com `Object o = "hi"` *08/dez: previsão certa, com o porquê.*
- [ ] O que vai numa interface e o que vai na classe *08/dez: pôs `radius` como parâmetro de `getArea` na interface; entendeu com "nenhum atributo é comum".*
- [ ] Por que a janela deslizante é O(n) *08/dez: disse "`left` anda no máximo uma vez"; é no máximo n vezes no total.*
- [ ] Tempo e espaço do #3 *08/dez: não deu tempo. 09/dez: a hora 3 não aconteceu; vai para 10/dez.*
- [x] Quem decide o código que roda numa chamada por variável de interface *09/dez: "o `Circle`" certo, mas disse que era por causa do cast; não há cast, é o objeto em tempo de execução.*
- [x] O pai chama um método que a filha sobrescreveu: qual roda *09/dez: "o da filha, porque o objeto é da filha", certo sozinho.*
- [x] Por que o `InstrumentedHashSet` conta em dobro *09/dez: previu 3; depois do trace explicou sozinho (o `add` sobrescrito roda dentro do `addAll` do pai).*
- [ ] Qual sobrecarga roda com `Shape s = new Circle(4)` *09/dez: previu `describe(Circle)`; é `describe(Shape)`. Em 08/dez acertou com `Object o = "hi"`; com subtipo próprio, caiu.*

## Errei na página em branco
- (prática, 08/dez) `new Shape(2)`: tentou instanciar a interface
- (prática, 08/dez) `shape.getArea` sem `()`
- (prática, 08/dez) `getArea(double radius)` na interface e na classe: o parâmetro sombreava o campo; o teste passava só porque usou 2 nos dois lugares
- (prática, 08/dez) Teste do `Square` só da área: faltou pôr o `Square` dentro do `totalArea`, que era o ponto da etapa

- (prática, 09/dez) `describe` devolvendo o próprio objeto: o teste não tinha como saber qual sobrecarga rodou
- (prática, 09/dez) `assertEquals(new Circle(4), ...)`: `Circle` sem `equals`, compara referência e fica vermelho sempre
- (prática, 09/dez) `push` com `add(size() - 1, s)`: entra antes do último. O fim é `size()`

## Dúvidas para levar ao tutor (IA)
- ~~Volto para onde parei ou sigo o cronograma?~~ *Respondida em 08/dez: segue a linha do dia; o que ficou para trás se decide no fechamento da etapa Java (26/dez).*
- ~~O limite da pilha ficou para sexta porque fui lento?~~ *Respondida em 09/dez: não; estava no plano de hoje e o tempo da hora 2 foi para o arquivo salvo no lugar errado, o `ShapeDescriber` refeito e o bug do `push`. Encaixa na sexta, que é de exceções.*
