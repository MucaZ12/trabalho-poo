/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.ui;

import br.ufjf.dcc.almoxarifado.Insumo;
import br.ufjf.dcc.androide.Androide;
import br.ufjf.dcc.androide.Falcao;
import br.ufjf.dcc.androide.FalcaoOrbital;
import br.ufjf.dcc.androide.Holo;
import br.ufjf.dcc.androide.Nautilus;
import br.ufjf.dcc.androide.Sentinela;
import br.ufjf.dcc.androide.Tita;
import br.ufjf.dcc.excecao.EstoqueInsuficienteException;
import br.ufjf.dcc.excecao.OficinaException;
import br.ufjf.dcc.habilidade.Autodidata;
import br.ufjf.dcc.habilidade.Voador;
import br.ufjf.dcc.oficina.Oficina;
import java.util.Scanner;

/**
 *
 * @author Murilo de Paiva Cazarim (202565074AC) & Miguel Ríspoli de Oliveira de Freitas (202565072AC)
 */
public class MenuConsole {

    private final Oficina oficina;
    private final Scanner scanner;

    public MenuConsole(Oficina oficina) {
        this.oficina = oficina;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() { //executa o loop principal do programa até que a opção de encerramento seja digitada
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            try {
                processarOpcao(opcao);
            } catch (OficinaException e) {
                System.out.println("\n[AVISO] " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("\n[ENTRADA INVÁLIDA] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("\n[ERRO INESPERADO] " + e.getMessage());
            }

        } while (opcao != 18);

        scanner.close();
    }

    private void exibirMenu() {  //imprime o menu e suas opções
        System.out.println("       OFICINA DE ANDROIDES - MENU PRINCIPAL      ");
        System.out.println(" 1. Cadastrar Androide");
        System.out.println(" 2. Listar Androides Cadastrados");
        System.out.println(" 3. Remover Androide");
        System.out.println(" 4. Exibir Informações do Androide");
        System.out.println(" 5. Exibir Estado Atual do Androide");
        System.out.println(" 6. Treinar no Circuito");
        System.out.println(" 7. Mapear Setor");
        System.out.println(" 8. Executar Diagnóstico");
        System.out.println(" 9. Lubrificar");
        System.out.println("10. Recarregar");
        System.out.println("11. Disputar Competição de Robótica");
        System.out.println("12. Usar Habilidade Especial");
        System.out.println("13. Repor Almoxarifado");
        System.out.println("14. Exibir Estatísticas");
        System.out.println("15. Exportar Estatísticas (CSV)");
        System.out.println("16. Importar Androides (CSV)");
        System.out.println("17. Exportar Androides (CSV)");
        System.out.println("18. Encerrar Sistema");
        System.out.println("=======================================\n");
    }
    //redireciona o usuario para sua escolha
    private void processarOpcao(int opcao) throws OficinaException, EstoqueInsuficienteException {
        switch (opcao) {
            case 1 -> cadastrarAndroide();
            case 2 -> oficina.listarAndroides();
            case 3 -> removerAndroide();
            case 4 -> exibirInformacoesAndroide();
            case 5 -> exibirEstadoAtualAndroide();
            case 6 -> treinarNoCircuito();
            case 7 -> mapearSetor();
            case 8 -> executarDiagnostico();
            case 9 -> lubrificarAndroide();
            case 10 -> recarregarAndroide();
            case 11 -> disputarCompeticao();
            case 12 -> usarHabilidadeEspecial();
            case 13 -> oficina.reporAlmoxarifado();
            case 14 -> oficina.exibirEstatisticas();
            case 15 -> oficina.exportarEstatisticas();
            case 16 -> importarAndroides();
            case 17 -> oficina.exportarAndroides();
            case 18 -> System.out.println("\nEncerrando o sistema da Oficina de Androides. Até logo!");
            default -> System.out.println("\nOpção inválida. Digite um número entre 1 e 18.");
        }
    }

    // Ações do Menu:

    private void cadastrarAndroide() {
        System.out.println("\n--- CADASTRAR NOVO ANDROIDE ---");
        System.out.println("Modelos disponíveis:");
        System.out.println("1. Falcão");
        System.out.println("2. Falcão Orbital");
        System.out.println("3. Holo");
        System.out.println("4. Sentinela");
        System.out.println("5. Nautilus");
        System.out.println("6. Titã");

        int modeloOpcao = lerInteiro("Selecione o modelo (1-6): ");
        if (modeloOpcao < 1 || modeloOpcao > 6) {
            System.out.println("Modelo inválido. Cadastro cancelado.");
            return;
        }

        String nome = lerTextoNaoVazio("Nome do androide: ");
        int idade = lerInteiroNaoNegativo("Idade (anos desde a montagem): ");

        Androide novo = switch (modeloOpcao) {
            case 1 -> new Falcao(nome, idade);
            case 2 -> new FalcaoOrbital(nome, idade);
            case 3 -> new Holo(nome, idade);
            case 4 -> new Sentinela(nome, idade);
            case 5 -> new Nautilus(nome, idade);
            case 6 -> new Tita(nome, idade);
            default -> null;
        };

        if (oficina.cadastrarAndroide(novo)) {
            System.out.println("Androide " + nome + " cadastrado com sucesso!");
        } else {
            System.out.println("Cadastro recusado: já existe um androide idêntico na oficina.");
        }
    }

    private void removerAndroide() { //remove pelo nome
        String nome = lerTextoNaoVazio("Informe o nome do androide a remover: ");
        if (oficina.removerAndroide(nome)) {
            System.out.println("Androide " + nome + " removido da frota.");
        } else {
            System.out.println("Androide não encontrado.");
        }
    }

    private void exibirInformacoesAndroide() { //imprime os atributos de determinado Androide 
        Androide androide = selecionarAndroide();
        if (androide != null) {
            System.out.println("\n" + androide.exibirInformacoes());
        }
    }

    private void exibirEstadoAtualAndroide() { //imprimes enums de estado
        Androide androide = selecionarAndroide();
        if (androide != null) {
            System.out.println("\n" + androide.exibirEstadoAtual());
        }
    }

    private void treinarNoCircuito() throws OficinaException { //executa treino
        Androide androide = selecionarAndroide();
        if (androide != null) {
            oficina.executarTreino(androide);
            System.out.println(androide.getNome() + " concluiu o treino no circuito!");
        }
    }

    private void mapearSetor() throws OficinaException { //executa o mapeamento
        Androide androide = selecionarAndroide();
        if (androide != null) {
            oficina.executarMapeamento(androide);
            System.out.println(androide.getNome() + " concluiu o mapeamento do setor!");
        }
    }

    private void executarDiagnostico() throws OficinaException { 
        Androide androide = selecionarAndroide();
        if (androide != null) {
            oficina.executarDiagnostico(androide);
            System.out.println(androide.getNome() + " concluiu o autodiagnóstico!");
        }
    }

    private void lubrificarAndroide() throws OficinaException, EstoqueInsuficienteException { 
        Androide androide = selecionarAndroide();
        if (androide == null) {
            return;
        }

        Insumo[] insumos = Insumo.values();
        System.out.println("\nINSUMOS DISPONÍVEIS NO ALMOXARIFADO ");
        for (int i = 0; i < insumos.length; i++) {
            int qtd = oficina.getAlmoxarifado().getQuantidade(insumos[i]);
            System.out.printf("%d. %s (+%d Lubrificação) | Estoque: %d%n",
                    i + 1, insumos[i].name(), insumos[i].getBonusLubrificacao(), qtd);
        }

        int escolha = lerInteiro("Escolha o insumo (1-" + insumos.length + "): ");
        if (escolha < 1 || escolha > insumos.length) {
            System.out.println("Insumo inválido. Operação cancelada.");
            return;
        }

        Insumo selecionado = insumos[escolha - 1];
        oficina.executarLubrificacao(androide, selecionado);
        System.out.println(androide.getNome() + " lubrificado com " + selecionado.name() + "!");
    }

    private void recarregarAndroide() throws OficinaException { 
        Androide androide = selecionarAndroide();
        if (androide != null) {
            oficina.executarRecarga(androide);
            System.out.println(androide.getNome() + " recarregado na estação!");
        }
    }

    private void disputarCompeticao() throws OficinaException { //faz o androide participar de torneio de robotica
        Androide androide = selecionarAndroide();
        if (androide != null) {
            oficina.executarCompeticao(androide);
            System.out.println(androide.getNome() + " disputou a competição de robótica!");
        }
    }

    private void usarHabilidadeEspecial() throws OficinaException {
        Androide androide = selecionarAndroide();
        if (androide == null) {
            return;
        }

        if (androide instanceof Autodidata && androide instanceof Voador) { 
            System.out.println("\nEste Falcão Orbital possui duas habilidades especiais:");
            System.out.println("1. Voar (+10 Estabilidade)");
            System.out.println("2. Aprender por Reforço (+40 Experiência, 1x por faixa de 10 níveis)");
            int escolha = lerInteiro("Escolha a habilidade (1 ou 2): ");
            if (escolha != 1 && escolha != 2) {
                System.out.println("Opção inválida. Operação cancelada.");
                return;
            }
            oficina.usarHabilidadeEspecial(androide, escolha);
        } else {
            oficina.usarHabilidadeEspecial(androide);
        }

        System.out.println(androide.getNome() + " executou sua habilidade especial!");
    }

    private void importarAndroides() {
        String caminho = lerTextoNaoVazio("Informe o caminho do arquivo CSV (ex: dados/extra.csv): ");
        oficina.importarAndroides(caminho);
    }

    //Métodos Auxiliares de leitura:

    private Androide selecionarAndroide() {
        if (oficina.getAndroides().isEmpty()) {
            System.out.println("Não há androides cadastrados na oficina.");
            return null;
        }
        oficina.listarAndroides();
        String nome = lerTextoNaoVazio("Digite o nome do androide: ");
        Androide encontrado = oficina.buscarPorNome(nome);
        if (encontrado == null) {
            System.out.println("Androide '" + nome + "' não encontrado.");
        }
        return encontrado;
    }

    private int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, digite um número inteiro.");
            }
        }
    }

    private int lerInteiroNaoNegativo(String mensagem) {
        while (true) {
            int valor = lerInteiro(mensagem);
            if (valor >= 0) {
                return valor;
            }
            System.out.println("O valor não pode ser negativo.");
        }
    }

    private String lerTextoNaoVazio(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            if (!entrada.isEmpty()) {
                return entrada;
            }
            System.out.println("Este campo não pode ficar vazio.");
        }
    }
}
