/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.oficina;

import br.ufjf.dcc.almoxarifado.Almoxarifado;
import br.ufjf.dcc.almoxarifado.Insumo;
import br.ufjf.dcc.androide.Androide;
import br.ufjf.dcc.enums.ModeloAndroide;
import br.ufjf.dcc.excecao.*;
import br.ufjf.dcc.habilidade.*;
import br.ufjf.dcc.io.EscritorCSV;
import br.ufjf.dcc.io.LeitorCSV;
import java.nio.file.Path;

import java.util.*;
/**
 *
 * @author Miguel Ríspoli de Oliveira de Freitas (202565072AC)
 */
public class Oficina {
    
    private final List<Androide> androides;
    private final Almoxarifado almoxarifado;
    
//controle da passagem de tempo
    private int turnoAtual;
    private int unidadesTempoNoTurno;
    
    private int totalAndroidesCriados;
    
    public Oficina() throws Exception {
        this.androides = new ArrayList<>();
        this.almoxarifado = new Almoxarifado();
        this.turnoAtual = 1;
        this.unidadesTempoNoTurno = 0;
        this.totalAndroidesCriados = 0;
        
        carregarDadosIniciais(); //caso os arquivos CSV falhem ao carregar
    }
    
    private void carregarDadosIniciais() throws Exception {
        LeitorCSV.carregarEstoque(Path.of("dados/estoque.csv"), this.almoxarifado);
        LeitorCSV.carregarAndroides(Path.of("dados/androides.csv"), this);
    }
    
    public boolean cadastrarAndroide(Androide novo) throws OficinaException {
        if (novo == null){
            throw new OficinaException("Não é possível cadastrar um androide nulo.");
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
        if (nome == null || nome.isBlank()) {
            return null;
        }
        for (Androide a : this.androides) {
            if (a.getNome().equalsIgnoreCase(nome)) {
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
        for (Androide a : this.androides) {
            System.out.printf("- %s [%s] | Nível: %d | Status: %s%n",
                    a.getNomeModelo(),
                    a.getNivel(),
                    a.getEstadoIntegridade().getDescricao());
        }
    }
    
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

    public void executarLubrificacao(Androide a, Insumo insumo) throws OficinaException {
        validarAtivo(a);
        if (this.almoxarifado.getQuantidade(insumo) <= 0) {
            throw new EstoqueInsuficienteException("Estoque insuficiente de " + insumo.getNomeExibicao() + ".");
        }
        a.lubrificar(insumo);
        this.almoxarifado.retirar(insumo);
        avancarTempo();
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

    public void usarHabilidadeEspecial(Androide a) throws OficinaException {
        validarAtivo(a);
        boolean executou = false;

        if (a instanceof Voador v) {
            v.voar();
            executou = true;
        }
        if (a instanceof Holografico h) {
            h.projetarHolograma();
            executou = true;
        }
        if (a instanceof Submersivel s) {
            s.submergir();
            executou = true;
        }
        if (a instanceof AutoReparavel ar) {
            ar.executarAutoReparo();
            executou = true;
        }
        if (a instanceof Autodidata ad) {
            ad.aprenderPorReforco();
            executou = true;
        }

        if (!executou) {
            throw new AtividadeInvalidaException("Este modelo de androide não possui habilidades especiais.");
        }

        avancarTempo();
    }
    
    public void reporAlmoxarifado() {
        this.almoxarifado.repor();
        System.out.println("Almoxarifado reabastecido com sucesso!");
    }

    private void validarAtivo(Androide a) throws OficinaException {
        if (a == null) {
            throw new OficinaException("Androide não informado.");
        }
        if (!a.isAtivo()) {
            throw new AndroideDesativadoException("O androide " + a.getNome() + " está desativado (Integridade = 0).");
        }
    }
    public void exibirEstatisticas() {
        System.out.println("\n==================================================");
        System.out.println("            ESTATÍSTICAS DA OFICINA               ");
        System.out.println("==================================================");
        System.out.println(" Total de androides criados: " + totalAndroidesCriados);
        System.out.println(" Androides atualmente na frota: " + androides.size());
        System.out.println(" Androides ativos: " + getQuantidadeAtivos());
        System.out.println(" Androides desativados: " + getQuantidadeDesativados());
        System.out.println(" Turno Atual: " + turnoAtual + " | Unidades de tempo consumidas: " + unidadesTempoNoTurno + "/5");
        
        System.out.println("\n--- Contagem por Modelo ---");
        for (ModeloAndroide m : ModeloAndroide.values()) {
            long count = androides.stream().filter(a -> a.getModelo() == m).count();
            System.out.println(" - " + m.getNomeExibicao() + ": " + count);
        }

        Androide maior = getAndroideMaiorNivel();
        Androide menor = getAndroideMenorNivel();
        System.out.println("\n Androide de Maior Nível: " + (maior != null ? maior.getNome() + " (Nível " + maior.getNivel() + ")" : "Nenhum"));
        System.out.println(" Androide de Menor Nível: " + (menor != null ? menor.getNome() + " (Nível " + menor.getNivel() + ")" : "Nenhum"));

        System.out.println("\n--- Estado do Almoxarifado ---");
        for (Insumo insumo : Insumo.values()) {
            System.out.printf(" - %s: %d un.%n", insumo.getNomeExibicao(), almoxarifado.getQuantidade(insumo));
        }
        System.out.println("==================================================");
    }

    public boolean exportarEstatisticas() {
        return EscritorCSV.exportarEstatisticas(this);
    }

    public boolean exportarAndroides() {
        return EscritorCSV.exportarAndroides(this.androides);
    }

    public void importarAndroides(String caminho) {
        try {
            List<Androide> novos = LeitorCSV.carregarAndroides(caminho);
            int adicionados = 0;
            for (Androide a : novos) {
                if (cadastrarAndroide(a)) {
                    adicionados++;
                }
            }
            System.out.println("Importação concluída. " + adicionados + " novo(s) androide(s) cadastrado(s).");
        } catch (Exception e) {
            System.out.println("[ERRO NA IMPORTAÇÃO] " + e.getMessage());
        }
    }

    // Getters auxiliares
    public List<Androide> getAndroides() { return Collections.unmodifiableList(androides); }
    public Almoxarifado getAlmoxarifado() { return almoxarifado; }
    public int getTurnoAtual() { return turnoAtual; }
    public int getUnidadesTempoNoTurno() { return unidadesTempoNoTurno; }
    public int getTotalAndroidesCriados() { return totalAndroidesCriados; }
    public int getQuantidadeAtivos() { return (int) androides.stream().filter(Androide::isAtivo).count(); }
    public int getQuantidadeDesativados() { return (int) androides.stream().filter(a -> !a.isAtivo()).count(); }

    public Androide getAndroideMaiorNivel() {
        return androides.stream().max(Comparator.comparingInt(Androide::getNivel)).orElse(null);
    }

    public Androide getAndroideMenorNivel() {
        return androides.stream().min(Comparator.comparingInt(Androide::getNivel)).orElse(null);
    }
    
}
