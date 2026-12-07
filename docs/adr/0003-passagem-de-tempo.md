# ADR 0003 Passagem de Tempo

Status: Aceita
Data: 2026-12-03
Autor principal: Miguel Ríspoli de Oliveira de Freitas (202565072AC)
Revisor: Murilo de Paiva Cazarim (202565074AC)

## Contexto
O sistema da oficina necessita gerenciar o ciclo de vida e a 
evolução dos androides através de duas regras de tempo e manutenção:
Simulação de Tempo e Turnos: Cada atividade executada com sucesso consome 1 unidade de tempo. 
A cada 5 unidades de tempo acumuladas, um turno se encerra e 
todos os androides ativos sofrem desgaste natural automático em seus atributos
(Bateria, Lubrificação e Estabilidade).
Encapsulamento do Firmware: É exigido que a atualização de firmware 
ocorra de forma automática quando o androide acumula 100 pontos de experiência e 
sobe de nível, impedindo que essa rotina seja chamada diretamente 
pelo usuário ou por classes externas.

## Decisão
Para atender esses requisitos e deixar o código o mais limpo e funcional possível, tomei as seguintes decisões:
Centralização do Tempo e Turnos na Oficina:
Optei por transformar a classe Oficina no relógio central do sistema. 
Para controlar o avanço temporal, defini nela os atributos privados turnoAtual e unidadesTempoNoTurno.
Garanti que apenas as atividades validadas e concluídas com êxito 
(como executarTreino, executarRecarga, executarLubrificacao, etc.) invoquem o método privado avancarTempo(). 
Tentativas não realizadas de ação ou operações de consulta não gastam tempo.
Quando o contador unidadesTempoNoTurno atinge 5, ele reinicia para 0, 
incrementei o turnoAtual e disparei o método aplicarDesgasteTurno(). 
Este método percorre a frota e solicita que cada androide ativo (isAtivo()) 
aplique suas perdas no modo de espera executando o seu próprio sofrerDesgasteTurno().
Encapsulamento Rígido da Atualização de Firmware:
Para impedir que o firmware seja acionado indevidamente por fora, 
defini o método de atualização com visibilidade protegida dentro da classe base Androide,
defini o método de atualização como protected abstract dentro da classe base Androide,
isolando ele completamente da API pública da oficina e da interface de usuário.
Acoplei a execução do firmware diretamente ao processo de ganho de experiência (ganharExperiencia).
Dessa forma, no momento em que a experiência atinge ou supera 100 pontos e o nível do androide é incrementado,
o próprio objeto chama o firmware de forma 100% automática, 
aplicando os benefícios específicos do modelo e recalculando a integridade sem que a 
Oficina ou o MenuConsole precisem intervir.
    
## Alternativas consideradas
- Delegar a contagem de tempo para a classe Androide: 
  Descartada: Faria com que cada androide mantivesse uma contagem individual de turnos,
  o que quebraria a regra de um tempo global para toda a oficina.
- Criar uma classe isolada GerenciadorTempo:
  Descartada: Adicionaria complexidade desnecessária ao projeto para controlar apenas dois contadores inteiros.
  A classe Oficina já atua como o controlador central do domínio.
- Deixar atualizarFirmware() private em Androide, com os modelos informando só o valor do bônus: seria a proteção 
  mais forte, mas exigiria mudar todos os modelos. Mantivemos o protected e aceitamos a limitação abaixo.

## Consequências
+ O firmware não faz parte de nenhuma API pública: o menu e a Oficina não conseguem chamá-lo.
+ Garante que a atualização de firmware é imune a chamadas indevidas pela camada de apresentação (MenuConsole).
+ A passagem do tempo fica centralizada em um único ponto (avancarTempo()), garantindo que apenas ações válidas 
  consumam unidades de tempo. 
- Exige atenção na Oficina para garantir que toda nova atividade implementada
  chame obrigatoriamente avancarTempo() ao final do fluxo.

## Classes e pacotes afetados
br.ufjf.dcc.oficina.Oficina, br.ufjf.dcc.androide.Androide, br.ufjf.dcc.androide.Falcao,
br.ufjf.dcc.androide.FalcaoOrbital, br.ufjf.dcc.androide.Holo, br.ufjf.dcc.androide.Sentinela, 
br.ufjf.dcc.androide.Nautilus, br.ufjf.dcc.androide.Tita, br.ufjf.dcc.ui.MenuConsole