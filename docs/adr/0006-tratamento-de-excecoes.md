# ADR 0006 Tratamento de Exceções de Domínio e Resiliência

Status: Aceita
Data: 2026-12-05
Autor principal: Murilo de Paiva Cazarim (202565074AC)
Revisor: Miguel Ríspoli de Oliveira de Freitas (202565072AC)

## Contexto
A especificação do trabalho exige que o sistema seja totalmente resiliente a falhas de entrada do usuário
no console, problemas na leitura de arquivos CSV e violações das regras de negócio do domínio, 
impedindo qualquer interrupção não planejada da execução.

## Decisão
Classe Base do Domínio: Criei OficinaException, herdando diretamente de java.lang.Exception, 
Polimento nos ADRs e EstoqueInsuficienteException agora herda de OficinaException
para servir de tipo ancestral a todos os erros previsíveis do sistema.
Exceções Especializadas:
 
AndroideDesativadoException: Lançada ao tentar submeter androides inativos (integridade = 0) a qualquer atividade.
AtividadeInvalidaException: Lançada quando o androide não possui os requisitos ou habilidades para executar a ação solicitada.
EstoqueInsuficienteException: Lançada quando a quantidade em estoque do insumo solicitado for menor ou igual a zero.
InsumoIncompativelException: Lançada quando o modelo do androide não aceita o insumo selecionado.
LinhaCSVInvalidaException: Lançada quando alguma linha ou coluna do arquivo CSV lido possui algum erro.

Mecanismo de Desacoplamento e Captura (UI): As classes de domínio (Androide, Almoxarifado) e de controle (Oficina) efetuam as validações e
propagam as falhas declarando throws OficinaException.
A classe MenuConsole envolve as invocações em blocos try-catch, tratando cada tipo de exceção individualmente,
exibindo a mensagem descritiva no terminal e mantendo o loop do menu ativo para novas tentativas do usuário.

## Alternativas consideradas
- Retorno de códigos de erro ou sinalizadores booleanos
  Descartada: Poluiria a assinatura dos métodos de negócio, esconderia a causa exata das falhas e exigiria condicionais profundas na interface para identificar a origem do erro.
- Utilização de exceções não checadas (RuntimeException):
  Descartada: Não forçaria a verificação explícita do compilador, aumentando a probabilidade de falhas não capturadas no loop do console.

## Consequências
+ Resiliência e Tolerância a Falhas: Cumpre a restrição de manter o programa em execução contínua mesmo diante de entradas ou estados inválidos.
+ Coesão e Desacoplamento (SRP): Remove todas as chamadas de exibição de erro (System.out.println) das classes de domínio e controle, concentrando o tratamento na camada de interface (MenuConsole).
+ Clareza de Mensagens: Fornece respostas contextuais diretas ao usuário sobre o motivo da falha de cada operação.
- Verborragia no Código: Exige cláusulas throws explícitas nas assinaturas dos métodos e blocos try-catch estruturados na classe MenuConsole.

## Classes e pacotes afetados
br.ufjf.dcc.excecao.*, br.ufjf.dcc.androide.Androide, br.ufjf.dcc.oficina.Oficina,
br.ufjf.dcc.io.LeitorCSV, br.ufjf.dcc.ui.MenuConsole

