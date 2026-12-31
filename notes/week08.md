# Semana 8

## O que estudei
- 27/dez: enum com campos, construtor e método (`ShippingType`); #238 em O(n²)
- 29/dez: exceções de domínio, checked vs unchecked; `Shipment` com duas regras; limite de peso como campo do enum; #238 em O(n) (prefixo e sufixo)
- 30/dez: `Optional` (`ofNullable`, `orElse`, `orElseThrow`, `map`); `ShipmentRegistry`; padrão de pilha; #155 Min Stack
- 31/dez: arquivos, `try-with-resources` e `AutoCloseable`; `ShipmentFileReader` com `@TempDir`; #150

## Perguntas que sei explicar
- Por que criar uma exceção de domínio em vez de usar `IllegalStateException`?
- Quando uma exceção checked vale o custo?
- Por que um campo no enum é melhor que um `switch`?
- Quando devolver `Optional` e quando lançar exceção?
- Como o `getMin` de uma pilha fica O(1)?
- Por que `try-with-resources` é melhor que fechar no `finally`?
- Em que ordem os recursos fecham, e antes ou depois do `catch`?

## Errei na página em branco
- (#238, 29/dez) 2º laço multiplicando só o vizinho da direita, sem acumulador
- (`Shipment`, 29/dez) testes de peso com 51 para todos os tipos: passariam com o limite errado; corrigido para 11, 31 e 51
- (`Shipment`, 29/dez) `switch` por tipo para o limite, de novo (mesma correção de 27/dez)
- (29/dez) peso negativo ainda é aceito no `Shipment`
- (30/dez) achei que `String name = findName(...)` compilava com o método devolvendo `Optional<String>`
- (`ShipmentRegistry`, 30/dez) teste punha direto no mapa: `register` podia ficar vazio e os testes continuavam verdes
- (#155, 30/dez) `pop` tirava o item errado do histórico e os 3 testes passavam
- (#155, 30/dez) pilha esvaziada: `get(-1)`; depois o primeiro `push` guardava o valor duas vezes (faltava o `else`)
- (`ShipmentFileReader`, 31/dez) `assertEquals` entre dois `Shipment` sem `equals`; e o teste esperava `EXPRESS` numa linha `STANDARD`
- (#150, 31/dez) `add` com `pop` virou fila; nenhum teste usava o operador `-`

## Dúvidas para levar ao tutor (IA)
