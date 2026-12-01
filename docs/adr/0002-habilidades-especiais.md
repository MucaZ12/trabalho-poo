# ADR 0002 Modelagem das habilidades especiais e controle de faixa de nível

Status: A revisar
Data: 2026-12-01
Autor principal: Murilo de Paiva Cazarim (202565074AC)
Revisor: Miguel Ríspoli de Oliveira de Freitas (202565072AC)

## Contexto
O sistema deve suportar cinco habilidades especiais distintas (`voar()`, `projetarHolograma()`, `submergir()`, `executarAutoReparo()` e 
`aprenderPorReforco()`), distribuídas apenas entre determinados modelos, sendo que o `FalcaoOrbital` acumula duas habilidades (`Voador` e `Autodidata`).
Além disso, o uso de qualquer habilidade exige que o androide esteja ativo, consome 1 unidade de tempo da oficina e, no caso de `aprenderPorReforco()`,
só pode ocorrer uma vez por faixa de 10 níveis (`0-9`, `10-19`, ..., `90-99`).

## Decisão
Criei o pacote `br.ufjf.dcc.habilidade` com cinco interfaces (`Voador`, `Holografico`, `Submersivel`, `AutoReparavel` e `Autodidata`),
cada uma declarando apenas o método da respectiva habilidade. Cada modelo implementa apenas as interfaces compatíveis (`Falcao` implementa 
`Voador`; `FalcaoOrbital` herda `Voador` e implementa `Autodidata`; `Holo` implementa `Holografico`; `Nautilus` implementa `Submersivel`; `Tita` implementa 
`AutoReparavel`; e `Sentinela` não implementa nenhuma). Na classe `FalcaoOrbital`, o atributo privado `ultimaFaixaReforco` (inicializado em `-1`) registra o 
índice da dezena de nível (`getModificadorNivel()`, equivalente a `nivel / 10`) em que o reforço foi executado pela última vez, bloqueando novas chamadas 
enquanto `faixaAtual <= ultimaFaixaReforco`. Na `Oficina`, o método `usarHabilidadeEspecial` identifica as interfaces via `instanceof`, permite escolher 
entre as duas habilidades no `FalcaoOrbital` e avança o tempo em 1 unidade.

## Alternativas consideradas
- Declarar todos os cinco métodos na superclasse `Androide` lançando exceção nos modelos incompatíveis: descartada por violar o Princípio da Segregação de 
Interfaces (ISP) e obrigar modelos como `Sentinela` a herdar contratos sem uso.
- Criar uma única interface `HabilidadeEspecial` com método genérico `executar()`: descartada por não preservar os nomes de métodos exigidos no enunciado e 
por dificultar o suporte a duas habilidades simultâneas no `FalcaoOrbital`.
- Controlar `aprenderPorReforco()` com um `Set<Integer>` de faixas já utilizadas: descartada porque o nível do androide nunca diminui, tornando um único 
inteiro `ultimaFaixaReforco` mais simples e econômico.

## Consequências
Garante coesão e aplica diretamente o Princípio da Segregação de Interfaces (ISP) e o Princípio da Responsabilidade Única (SRP) do SOLID, evitando métodos 
vazios nas subclasses. Como consequência, a `Oficina` e o `MenuConsole` precisam verificar a implementação das interfaces em tempo de execução 
(`instanceof`) para acionar a habilidade correspondente.

## Classes e pacotes afetados
br.ufjf.dcc.habilidade.Voador, br.ufjf.dcc.habilidade.Holografico, br.ufjf.dcc.habilidade.Submersivel, br.ufjf.dcc.habilidade.AutoReparavel, 
br.ufjf.dcc.habilidade.Autodidata, br.ufjf.dcc.androide.Falcao, br.ufjf.dcc.androide.FalcaoOrbital, br.ufjf.dcc.androide.Holo, br.ufjf.dcc.androide.Nautilus,
br.ufjf.dcc.androide.Tita, br.ufjf.dcc.oficina.Oficina