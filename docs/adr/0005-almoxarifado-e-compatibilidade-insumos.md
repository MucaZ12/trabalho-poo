# ADR 0005 Gestão do almoxarifado e compatibilidade de insumos

Status: A revisar
Data: 2026-12-05
Autor principal: Murilo de Paiva Cazarim (202565074AC)
Revisor: Miguel Ríspoli de Oliveira de Freitas (202565072AC)

## Contexto
O sistema precisa controlar o estoque de sete insumos fixos utilizados na lubrificação dos androides, decrementando uma unidade a cada 
uso e aplicando a regra de reposição (+5 unidades para insumos com menos de 3 unidades). Além disso, cada modelo aceita apenas insumos 
específicos e a compatibilidade não é herdada: o `FalcaoOrbital` herda de `Falcao`, mas não pode utilizar `OLEO_SINTETICO`.

## Decisão
No pacote `br.ufjf.dcc.almoxarifado`, criou-se o enumerador `Insumo` associando cada constante ao seu bônus numérico de lubrificação 
(`+20`, `+35` ou `+50`). A classe `Almoxarifado` encapsula um `EnumMap<Insumo, Integer>` privado inicializado com zero para todos os insumos, 
expondo apenas operações controladas (`getQuantidade`, `definirQuantidade`, `retirar` retornando `boolean` e `repor`) e devolvendo 
`Collections.unmodifiableMap` em `getEstoque()`. A validação de compatibilidade ficou centralizada na classe `Oficina` (`validarCompatibilidadeInsumo`), 
que compara explicitamente o retorno de `getNomeModelo()` (`"FALCAO"` versus `"FALCAO_ORBITAL"`) via `switch` antes de acionar a lubrificação ou retirar 
unidades do estoque, lançando `InsumoIncompativelException` ou `EstoqueInsuficienteException` em caso de falha.

## Alternativas consideradas
- Validar compatibilidade via polimorfismo ou `instanceof` na hierarquia de `Androide`: descartada porque `FalcaoOrbital` é subclasse de `Falcao`, 
o que faria `androide instanceof Falcao` aceitar indevidamente o `OLEO_SINTETICO` e quebraria o Princípio da Substituição de Liskov (LSP) se sobrescrito 
para lançar erro.
- Armazenar objetos de insumo com atributo `quantidade` em uma `ArrayList`: descartada por permitir duplicidade de chaves e exigir buscas lineares em 
vez de acesso direto por enumeração.

## Consequências
Garante forte encapsulamento do estoque (nenhuma classe externa altera quantidades diretamente), aplica o Princípio da Responsabilidade Única (SRP) ao 
separar armazenamento de estoque (`Almoxarifado`) da orquestração das regras da oficina (`Oficina`), e elimina falhas de herança na compatibilidade do 
`FalcaoOrbital`. Em contrapartida, a inclusão de um novo modelo no sistema exige atualizar o `switch` de compatibilidade na `Oficina`.

## Classes e pacotes afetados
br.ufjf.dcc.almoxarifado.Insumo, br.ufjf.dcc.almoxarifado.Almoxarifado, br.ufjf.dcc.oficina.Oficina, br.ufjf.dcc.excecao.InsumoIncompativelException, 
br.ufjf.dcc.excecao.EstoqueInsuficienteException