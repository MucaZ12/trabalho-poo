# ADR 0001 Hierarquia de modelos de androides

Status: Aceita
Data: 2026-12-01
Autor principal: Murilo de Paiva Cazarim (202565074AC)
Revisor: Miguel Ríspoli de Oliveira de Freitas (202565072AC)

## Contexto
O sistema precisa representar seis modelos distintos de androides com atributos em comum
(nome, idade, nível, experiência, bateria, lubrificação, estabilidade e integridade), 
mas com custos e ganhos específicos por atividade. 
Nenhum androide pode ser instanciado como genérico, 
e o Falcão Orbital deve compartilhar todas as tabelas do Falcão comum.

## Decisão
Criei a classe abstrata `Androide` no pacote `br.ufjf.dcc.androide` 
encapsulando todos os atributos privados, o cálculo de integridade,
o modificador de nível e as validações de pré-requisitos. 
Os modelos concretos (`Falcao`, `Holo`, `Sentinela`, `Nautilus` e `Tita`) 
herdam de `Androide` e sobrescrevem apenas os métodos protegidos de efeito de cada atividade.
A classe `FalcaoOrbital` herda diretamente de `Falcao`.

## Alternativas consideradas
- Uma única classe `Androide` com atributo `enum Modelo` e blocos `switch/if`: 
  descartada por violar o princípio Aberto/Fechado (OCP) e 
  concentrar regras de todos os modelos em um único arquivo.
- `FalcaoOrbital` herdando diretamente de `Androide`: 
  descartada por obrigar a duplicação de todas as tabelas de atividades e desgaste do `Falcao`.

## Consequências
+ Melhora o reuso de código e aplica polimorfismo e o princípio Aberto/Fechado (SOLID) dentro da hierarquia: 
as regras de cada atividade de um modelo novo ficam só na sua subclasse, e o fluxo das atividades em Androide e na Oficina não muda.
- Como ponto de atenção, exige cuidado na verificação de compatibilidade de insumos 
  para não herdar óleos incompatíveis do `Falcao` no `FalcaoOrbital`.

## Classes e pacotes afetados
br.ufjf.dcc.androide.Androide, br.ufjf.dcc.androide.Falcao, br.ufjf.dcc.androide.FalcaoOrbital,
br.ufjf.dcc.androide.Holo, br.ufjf.dcc.androide.Sentinela, br.ufjf.dcc.androide.Nautilus, br.ufjf.dcc.androide.Tita

