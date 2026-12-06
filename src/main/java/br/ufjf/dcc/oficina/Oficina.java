/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.oficina;

import br.ufjf.dcc.almoxarifado.Almoxarifado;
import br.ufjf.dcc.almoxarifado.Insumo;
import br.ufjf.dcc.androide.Androide;
import br.ufjf.dcc.excecao.*;
import br.ufjf.dcc.habilidade.*;
import br.ufjf.dcc.io.EscritorCSV;
import br.ufjf.dcc.io.LeitorCSV;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.util.*;
/**
 *
 * @author Miguel Ríspoli de Oliveira de Freitas (202565072AC)
 */
public class Oficina {

    private static final String[] MODELOS_SUPORTADOS = {
        "FALCAO", "FALCAO_ORBITAL", "HOLO", "SENTINELA", "NAUTILUS", "TITA"
    };

    private final List<Androide> androides;     // Lista de androides cadastrados
    private final Almoxarifado almoxarifado; 

    private int turnoAtual;                     // Número do turno atual da simulação
    private int unidadesTempoNoTurno;           //Contador de tempo (0 a 4)
    private int totalAndroidesCriados;          // Histórico total de androides criados

    public Oficina() {
        this.androides = new ArrayList<>();
        this.almoxarifado = new Almoxarifado();
        this.turnoAtual = 1;
        this.unidadesTempoNoTurno = 0;
        this.totalAndroidesCriados = 0;

        carregarDadosIniciais();
    }
    
    private void carregarDadosIniciais() {      //Chama o LeitorCSV para ler estoque.csv e androides.csv
        LeitorCSV.carregarEstoque(Paths.get("dados/estoque.csv"), this.almoxarifado);
        LeitorCSV.carregarAndroides(Paths.get("dados/androides.csv"), this);
    }
    //Gestão da Frota:
    
    public boolean cadastrarAndroide(Androide novo) { // Adiciona androide se não for duplicado
        if (novo == null) {
            return false;
        }
        if (this.androides.contains(novo)) {
            return false;
        }
        this.androides.add(novo);
        this.totalAndroidesCriados++;
        return true;
    }

    public boolean removerAndroide(String nome) {
        Androide alvo = buscarPorNome(nome);
        if (alvo != null) {
            return this.androides.remove(alvo);
        }
        return false;
    }

    public Androide buscarPorNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return null;
        }
        for (Androide a : this.androides) {
            if (a.getNome().equalsIgnoreCase(nome.trim())) {
                return a;
            }
        }
        return null;
    }

    public void listarAndroides() {
        if (this.androides.isEmpty()) {
            System.out.println("Nenhum androide cadastrado na oficina.");
            return;
        }
        System.out.println("\n--- FROTA DE ANDROIDES ---");
        for (int i = 0; i < this.androides.size(); i++) {
            Androide a = this.androides.get(i);
            System.out.printf("%d. %s [%s] | Nível: %d | Integridade: %d (%s)%n",
                    i + 1,
                    a.getNome(),
                    a.getNomeModelo(),
                    a.getNivel(),
                    a.getIntegridade(),
                    a.getEstadoIntegridade());
        }
    }

    //Controle de Tempo e Desgaste:
    private void avancarTempo() {
        this.unidadesTempoNoTurno++;
        if (this.unidadesTempoNoTurno >= 5) {
            this.unidadesTempoNoTurno = 0;
            this.turnoAtual++;
            aplicarDesgasteTurno();
        }
    }

    private void aplicarDesgasteTurno() {
        System.out.println("\n[SIMULAÇÃO] Fim de turno! Desgaste natural aplicado à frota.");
        for (Androide a : this.androides) {
            if (a.isAtivo()) {
                a.sofrerDesgasteTurno();
            }
        }
    }

    //Execução de Atividades:

    public void executarTreino(Androide a) throws OficinaException {
        validarAtivo(a);
        a.treinarNoCircuito();
        avancarTempo();
    }

    public void executarMapeamento(Androide a) throws OficinaException {
        validarAtivo(a);
        a.mapearSetor();
        avancarTempo();
    }

    public void executarDiagnostico(Androide a) throws OficinaException {
        validarAtivo(a);
        a.executarDiagnostico();
        avancarTempo();
    }

    public void executarLubrificacao(Androide a, Insumo insumo) throws OficinaException, EstoqueInsuficienteException {
        validarAtivo(a);
        if (insumo == null) {
            throw new InsumoIncompativelException("Insumo não informado.");
        }
        validarCompatibilidadeInsumo(a, insumo);

        if (this.almoxarifado.getQuantidade(insumo) <= 0) {
            throw new EstoqueInsuficienteException("Estoque insuficiente de " + insumo.name() + ".");
        }

        a.lubrificar(insumo);
        this.almoxarifado.retirar(insumo);
        avancarTempo();
    }

    private void validarCompatibilidadeInsumo(Androide a, Insumo insumo) throws InsumoIncompativelException {
        String modelo = a.getNomeModelo();
        boolean compativel = switch (insumo) {
            case KIT_MANUTENCAO -> true;
            case OLEO_SINTETICO -> modelo.equals("FALCAO") || modelo.equals("SENTINELA");
            case OLEO_AVIACAO -> modelo.equals("FALCAO") || modelo.equals("FALCAO_ORBITAL");
            case LUBRIFICANTE_GRAFITE -> modelo.equals("HOLO") || modelo.equals("FALCAO_ORBITAL");
            case OLEO_SILICONE -> modelo.equals("HOLO") || modelo.equals("NAUTILUS");
            case GRAXA_LITIO -> modelo.equals("SENTINELA") || modelo.equals("TITA");
            case GRAXA_ALTA_PRESSAO -> modelo.equals("TITA") || modelo.equals("NAUTILUS");
        };

        if (!compativel) {
            throw new InsumoIncompativelException(
                "O insumo " + insumo.name() + " não é compatível com o modelo " + modelo + "."
            );
        }
    }

    public void executarRecarga(Androide a) throws OficinaException {
        validarAtivo(a);
        a.recarregar();
        avancarTempo();
    }

    public void executarCompeticao(Androide a) throws OficinaException {
        validarAtivo(a);
        a.disputarCompeticao();
        avancarTempo();
    }

    /**
     * Executa a habilidade especial única do modelo (ou voar por padrão no Falcão Orbital).
     * @param a
     * @throws br.ufjf.dcc.excecao.OficinaException
     */
    public void usarHabilidadeEspecial(Androide a) throws OficinaException {
        usarHabilidadeEspecial(a, 1);
    }

    /**
     * Executa a habilidade especial do androide. Para o Falcão Orbital:
     * opcao 1 = voar(), opcao 2 = aprenderPorReforco().
     * @param a
     * @param opcao
     * @throws br.ufjf.dcc.excecao.OficinaException
     */
    public void usarHabilidadeEspecial(Androide a, int opcao) throws OficinaException {
        validarAtivo(a);

        if (a instanceof Autodidata && a instanceof Voador) {
            if (opcao == 2) {
                ((Autodidata) a).aprenderPorReforco();
            } else {
                ((Voador) a).voar();
            }
        } else if (a instanceof Voador voador) {
            voador.voar();
        } else if (a instanceof Holografico holografico) {
            holografico.projetarHolograma();
        } else if (a instanceof Submersivel submersivel) {
            submersivel.submergir();
        } else if (a instanceof AutoReparavel autoReparavel) {
            autoReparavel.executarAutoReparo();
        } else {
            throw new AtividadeInvalidaException(
                "O modelo " + a.getNomeModelo() + " não possui habilidades especiais."
            );
        }

        avancarTempo();
    }

    //Regras do Almoxarifado e IO
    public void reporAlmoxarifado() { // Aplica a regra de reposição (+5 itens se estoque < 3)
        this.almoxarifado.repor();
        System.out.println("Almoxarifado reabastecido com sucesso!");
    }

    private void validarAtivo(Androide a) throws OficinaException { // Garante que o androide não está desativado (Integridade > 0)
        if (a == null) {
            throw new OficinaException("Androide não encontrado ou não informado.");
        }
        if (!a.isAtivo()) {
            throw new AndroideDesativadoException(
                "O androide " + a.getNome() + " está desativado (Integridade = 0)."
            );
        }
    }

    //Getters e Estatísticas:

    public void exibirEstatisticas() {
        System.out.println("\n==================================================");
        System.out.println("            ESTATÍSTICAS DA OFICINA               ");
        System.out.println("==================================================");
        System.out.println(" Total de androides criados: " + totalAndroidesCriados);
        System.out.println(" Androides atualmente na frota: " + androides.size());
        System.out.println(" Androides ativos: " + getQuantidadeAtivos());
        System.out.println(" Androides desativados: " + getQuantidadeDesativados());
        System.out.println(" Turno Atual: " + turnoAtual + " | Unidades de tempo no turno: " + unidadesTempoNoTurno + "/5");

        System.out.println("\n--- Contagem por Modelo ---");
        for (String modelo : MODELOS_SUPORTADOS) {
            long count = androides.stream()
                    .filter(a -> a.getNomeModelo().equals(modelo))
                    .count();
            System.out.println(" - " + modelo + ": " + count);
        }

        Androide maior = getAndroideMaiorNivel();
        Androide menor = getAndroideMenorNivel();
        System.out.println("\n Androide de Maior Nível: "
                + (maior != null ? maior.getNome() + " (Nível " + maior.getNivel() + ")" : "Nenhum"));
        System.out.println(" Androide de Menor Nível: "
                + (menor != null ? menor.getNome() + " (Nível " + menor.getNivel() + ")" : "Nenhum"));

        System.out.println("\n--- Estado do Almoxarifado ---");
        for (Insumo insumo : Insumo.values()) {
            System.out.printf(" - %s: %d un.%n", insumo.name(), almoxarifado.getQuantidade(insumo));
        }
        System.out.println("==================================================");
    }

    public boolean exportarEstatisticas() {
        try {
            Path gerado = EscritorCSV.exportarEstatisticas(this);
            System.out.println("Estatísticas exportadas com sucesso em: " + gerado);
            return true;
        } catch (IOException e) {
            System.out.println("Erro ao exportar estatísticas: " + e.getMessage());
            return false;
        }
    }

    public boolean exportarAndroides() {
        try {
            Path gerado = EscritorCSV.exportarAndroides(this.androides);
            System.out.println("Androides exportados com sucesso em: " + gerado);
            return true;
        } catch (IOException e) {
            System.out.println("Erro ao exportar androides: " + e.getMessage());
            return false;
        }
    }

    public void importarAndroides(String caminho) {
        if (caminho == null || caminho.trim().isEmpty()) {
            System.out.println("Caminho do arquivo inválido.");
            return;
        }
        int antes = this.totalAndroidesCriados;
        LeitorCSV.carregarAndroides(Paths.get(caminho.trim()), this);
        int adicionados = this.totalAndroidesCriados - antes;
        System.out.println("Importação concluída. " + adicionados + " novo(s) androide(s) cadastrado(s).");
    }

    // ==================== GETTERS ====================
    
    public Map<String, Integer> getQuantidadePorModelo() {
    Map<String, Integer> contagem = new LinkedHashMap<>();
    for (String modelo : MODELOS_SUPORTADOS) {
        int qtd = (int) androides.stream()
                .filter(a -> a.getNomeModelo().equals(modelo))
                .count();
        contagem.put(modelo, qtd);
    }
    return contagem;
    }

    public List<Androide> getAndroides() {
        return Collections.unmodifiableList(androides);
    }

    public Almoxarifado getAlmoxarifado() {
        return almoxarifado;
    }

    public int getTurnoAtual() {
        return turnoAtual;
    }

    public int getUnidadesTempoNoTurno() {
        return unidadesTempoNoTurno;
    }

    public int getTotalAndroidesCriados() {
        return totalAndroidesCriados;
    }

    public int getQuantidadeAtivos() {
        return (int) androides.stream().filter(Androide::isAtivo).count();
    }

    public int getQuantidadeDesativados() {
        return (int) androides.stream().filter(a -> !a.isAtivo()).count();
    }

    public Androide getAndroideMaiorNivel() {
        return androides.stream().max(Comparator.comparingInt(Androide::getNivel)).orElse(null);
    }

    public Androide getAndroideMenorNivel() {
        return androides.stream().min(Comparator.comparingInt(Androide::getNivel)).orElse(null);
    }
}