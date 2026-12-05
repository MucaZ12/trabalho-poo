# ADR 0005 Gestão do almoxarifado e compatibilidade de insumos

Status: A revisar
Data: 2026-12-05
Autor principal: Murilo de Paiva Cazarim (202565074AC)
Revisor: Miguel Ríspoli de Oliveira de Freitas (202565072AC)

## Contexto
Precisei estruturar o controle de estoque dos sete insumos fixos utilizados na lubrificação dos androides, garantindo o decremento de uma unidade a 
cada uso e aplicando a regra de reposição (+5 unidades para insumos com menos de 3 unidades). Além disso, cada modelo aceita apenas insumos específicos 
e a compatibilidade não é herdada: o `FalcaoOrbital` herda de `Falcao`, mas não pode utilizar `OLEO_SINTETICO`.

## Decisão
No pacote `br.ufjf.dcc.almoxarifado`, criei o enumerador `Insumo` associando cada constante ao seu bônus numérico de lubrificação (`+20`, `+35` ou `+50`). 
Na classe `Almoxarifado`, encapsulei um `EnumMap<Insumo, Integer>` privado inicializado com zero para todos os insumos, expondo apenas operações controladas 
(`getQuantidade`, `definirQuantidade`, `retirar` retornando `boolean` e `repor`) e devolvendo `Collections.unmodifiableMap` em `getEstoque()`. Além disso, centralizei a 
validação de compatibilidade na classe `Oficina` (`validarCompatibilidadeInsumo`), onde comparo explicitamente o retorno de `getNomeModelo()` (`"FALCAO"` versus 
`"FALCAO_ORBITAL"`) via `switch` antes de acionar a lubrificação ou retirar unidades do estoque, lançando `InsumoIncompativelException` ou `EstoqueInsuficienteException` 
em caso de falha.

## Alternativas consideradas
- Validar compatibilidade via polimorfismo ou `instanceof` na hierarquia de `Androide`: descartei essa opção porque `FalcaoOrbital` é subclasse de `Falcao`,
 o que faria `androide instanceof Falcao` aceitar indevidamente o `OLEO_SINTETICO` e quebraria o Princípio da Substituição de Liskov (LSP) caso eu 
sobrescrevesse o método para lançar erro.
- Armazenar objetos de insumo com atributo `quantidade` em uma `ArrayList`: também descartei essa abordagem por permitir duplicidade de chaves e exigir 
buscas lineares em vez de acesso direto por enumeração.

## Consequências
Com essa decisão, garanti um forte encapsulamento do estoque (nenhuma classe externa altera quantidades diretamente), apliquei o Princípio da 
Responsabilidade Única (SRP) ao separar o armazenamento de estoque (`Almoxarifado`) da orquestração das regras da oficina (`Oficina`) e eliminei falhas 
de herança na compatibilidade do `FalcaoOrbital`. Em contrapartida, a inclusão de um novo modelo no sistema exigirá atualizar o `switch` de compatibilidade 
na `Oficina`.

## Classes e pacotes afetados
br.ufjf.dcc.almoxarifado.Insumo, br.ufjf.dcc.almoxarifado.Almoxarifado, br.ufjf.dcc.oficina.Oficina, br.ufjf.dcc.excecao.InsumoIncompativelException, 
br.ufjf.dcc.excecao.EstoqueInsuficienteException