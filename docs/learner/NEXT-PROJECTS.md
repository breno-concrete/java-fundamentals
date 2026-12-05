# Próximos projetos

Ideias decididas para depois do projeto ativo, na ordem. Um projeto ativo por vez.
Aqui fica só a ideia por cima: o plano e o cronograma de cada um vão para o repo do projeto, quando ele começar.

Ordem decidida em 04/dez/2026: **Probation → git law → projeto em C**.

## 1. git law: o "git blame" das leis brasileiras

**O problema.** Uma lei, como a CLT ou o CDC, é alterada por dezenas de outras leis ao longo dos anos.
Para saber o que um artigo dizia numa data, hoje alguém lê o texto compilado do Planalto, cheio de trechos riscados, e monta a resposta à mão.
Advogado precisa disso o tempo todo (vale a lei em vigor na data dos fatos), e IAs jurídicas costumam citar uma redação antiga como se fosse a atual.

**A ideia.** Tratar cada lei como um repositório git:

1. Ler a lei original e as leis que a alteraram.
2. Montar a lei como uma árvore: artigo → parágrafo → inciso → alínea.
3. A IA traduz cada comando de alteração ("o art. 5º passa a vigorar acrescido do seguinte § 3º") numa operação estruturada: inserir, trocar ou revogar, em tal ponto da árvore.
4. Um motor determinístico em Java aplica as operações em ordem. Cada versão vira um commit, com a data em que passou a valer.
5. Responder: o texto de um artigo numa data, qual lei mudou cada parágrafo (*blame*) e o que mudou entre duas datas. Por uma API e um servidor MCP, para ferramentas de IA citarem o texto certo para a data.

**Como saber se funciona.** O Planalto publica o texto compilado de cada lei: ele é o gabarito.
Começar só com o CDC e medir quantos artigos o motor reproduz idênticos, com o critério escrito antes de rodar (ex.: pelo menos 95%).

**O que ensina.** Parser de texto bagunçado, diff de árvore, datas de vigência no Postgres, JGit, Spring e avaliação de uma IA contra um gabarito.

**Conferir antes de começar.** Se o Senado ou o LexML já entregam o texto de uma lei por data numa API.
Em 04/dez/2026 não apareceu nenhum repositório git da legislação brasileira com histórico de commits; o mais perto é a Base de Normas Jurídicas Brasileiras (UFMG), em formato LexML.

## 2. Projeto em C

Recriar do zero algo que já existe, com o mínimo de IA no código, para aprender o que o Java esconde (memória, ponteiros, sistema operacional, rede).
É um projeto pelo gosto da engenharia: pode andar mais devagar. O currículo vem do estágio e do git law.
Começa depois do git law, nesta ordem (decidida em 04/dez/2026):

1. **Aviões (ADS-B).** Um receptor de rádio USB (RTL-SDR, cerca de R$150) capta o sinal que os aviões transmitem. O código em C decodifica bit a bit e mostra num mapa os voos que passam por cima de casa. Ensina processamento de sinal, protocolo binário e CRC. Uns 1 a 2 meses em ritmo leve.
2. **VPN própria.** Um túnel criptografado entre duas máquinas, no estilo do WireGuard, sobre uma interface virtual (TUN). A meta é navegar na internet passando pelo túnel. Ensina rede de verdade: UDP, handshake, criptografia (de uma biblioteca, não escrita à mão) e NAT. Uns 2 a 3 meses. Precisa de Linux ou WSL.

**Horizonte, sem compromisso:** uma mini-nuvem do zero (hypervisor, sistema operacional e pilha de rede próprios). Levaria 1 a 2 anos; a VPN já é um pedaço dela.
**Ideia futura, fora do C:** um mini-Kubernetes em Java ou Go, como projeto de currículo.
