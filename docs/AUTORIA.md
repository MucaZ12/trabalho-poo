# Autoria do grupo 202565074AC-202565072AC

## Murilo de Paiva Cazarim (202565074AC)
Classes e pacotes: br.ufjf.dcc.androide.Androide, br.ufjf.dcc.androide.Falcao, br.ufjf.dcc.androide.FalcaoOrbital, 
br.ufjf.dcc.androide.Holo, br.ufjf.dcc.androide.Nautilus, br.ufjf.dcc.androide.Sentinela, br.ufjf.dcc.androide.Tita, 
br.ufjf.dcc.habilidade.Voador, br.ufjf.dcc.habilidade.Holografico, br.ufjf.dcc.habilidade.Submersivel, br.ufjf.dcc.habilidade.AutoReparavel, 
br.ufjf.dcc.habilidade.Autodidata, br.ufjf.dcc.io.EscritorCSV, br.ufjf.dcc.excecao.OficinaException, 
br.ufjf.dcc.excecao.AndroideDesativadoException, br.ufjf.dcc.excecao.AtividadeInvalidaException, br.ufjf.dcc.excecao.EstoqueInsuficienteException, 
br.ufjf.dcc.excecao.InsumoIncompativelException, br.ufjf.dcc.excecao.LinhaCSVInvalidaException, br.ufjf.dcc.ui.Main, br.ufjf.dcc.ui.MenuConsole
Diagrama UML: hierarquia de modelos de androides, interfaces de habilidades especiais, enumeradores de estado e camada de entrada e saída CSV (io)
ADRs: autor principal dos ADRs 0001, 0002 e 0006; revisor dos ADRs 0002, 0003, 0004 e 0005
Funcionalidades: modelagem dos atributos e cálculo de integridade, modificador de nível, regras das atividades por modelo, atualização automática de 
firmware, habilidades especiais, leitura/validação e exportação de arquivos CSV

## Miguel Ríspoli de Oliveira de Freitas (202565072AC)
Classes e pacotes: br.ufjf.dcc.oficina.Oficina, br.ufjf.dcc.almoxarifado.Almoxarifado, br.ufjf.dcc.almoxarifado.Insumo, br.ufjf.dcc.enums.EstadoIntegridade,
br.ufjf.dcc.enums.EstadoBateria, br.ufjf.dcc.enums.EstadoLubrificacao, br.ufjf.dcc.enums.EstadoEstabilidade, br.ufjf.dcc.ui.MenuConsole,
br.ufjf.dcc.io.LeitorCSV
Diagrama UML: núcleo de gestão da oficina, almoxarifado e insumos, hierarquia de exceções de domínio e interface de usuário (ui)
ADRs: autor principal dos ADRs 0002, 0003, 0004 e 0005; revisor dos ADRs 0001, 0002 e 0006
Funcionalidades: cadastro, listagem, busca e remoção de androides, controle de passagem do tempo por turnos e desgaste natural, gestão de estoque e 
compatibilidade de insumos, estatísticas globais da oficina, hierarquia de exceções e menu interativo via console