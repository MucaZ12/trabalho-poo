/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.androide;

import br.ufjf.dcc.almoxarifado.Insumo;
import br.ufjf.dcc.enums.*;
import java.util.HashSet;
import java.util.Set;
import br.ufjf.dcc.excecao.*;
import java.util.Objects;

/**
 *
 * @author Murilo de Paiva Cazarim (202565074AC)
 */
public abstract class Androide {
    
    private static final int MIN_ATRIBUTO = 0;
    private static final int MAX_ATRIBUTO = 99;
    private static final int MAX_NIVEL = 99;
    private static final int XP_POR_NIVEL = 100;
    private static final int ATRIBUTO_INICIAL_CADASTRO = 80; //caso nada seja digitado, o atributo assume 80
    
    private String nome, ultimaAtividade;
    
    private int idade, nivel, experiencia, bateria, lubrificacao, estabilidade, integridade;
    
    private Set<Integer> competicoesDisputadas;
    
    
    public Androide(String nome, int idade) {
        this(
            nome,
            idade,
            0,
            0,
            ATRIBUTO_INICIAL_CADASTRO,
            ATRIBUTO_INICIAL_CADASTRO,
            ATRIBUTO_INICIAL_CADASTRO
        );
    }
    
    public Androide(String nome, int idade, int nivel, int experiencia, int bateria, int lubrificacao, int estabilidade) {
            if (nome == null || nome.trim().isEmpty()) {
                throw new IllegalArgumentException("O nome do androide não pode ser vazio.");
            }
            if (idade < 0) {
                throw new IllegalArgumentException("A idade do androide não pode ser negativa.");
            }

        this.nome = nome.trim();
        this.idade = idade;
        this.nivel = validarIntervalo(nivel);
        this.experiencia = validarIntervalo(experiencia);
        this.bateria = validarIntervalo(bateria);
        this.lubrificacao = validarIntervalo(lubrificacao);
        this.estabilidade = validarIntervalo(estabilidade);
        this.ultimaAtividade = "";
        this.competicoesDisputadas = new HashSet<>();

        recalcularIntegridade();
    }
    
    private int limitarAtributo(int valor) {  //caso seja digitado um valor inválido, ele é corrigido automaticamente
        if (valor < MIN_ATRIBUTO) {
            return MIN_ATRIBUTO;
        }
        if (valor > MAX_ATRIBUTO) {
            return MAX_ATRIBUTO;
        }
        return valor;
    }
        
    private int validarIntervalo(int valor) {  //mantém o valor sempre dentro do intervalo predefinido
        if (valor < MIN_ATRIBUTO || valor > MAX_ATRIBUTO) {
            throw new IllegalArgumentException(
                "Valor fora do intervalo permitido (0 a 99): " + valor
            );
        }
        return valor;
    }
    
    private void recalcularIntegridade() { //integridade == 0, signigica que o robô já era 
        if (this.bateria == 0 || this.lubrificacao == 0 || this.estabilidade == 0) {
            this.integridade = 0;
        } else {
            this.integridade = (this.bateria + this.lubrificacao + this.estabilidade) / 3;
        }
    }
    
    public boolean isAtivo() {
        return this.integridade > 0;
    }
    
    private void verificarSubidaNivel() {//limita o nivel maximo que o androide pode ter e regula subida de nivel pelo xp
        if (this.nivel >= MAX_NIVEL) {
            this.experiencia = Math.min(this.experiencia, MAX_ATRIBUTO);
            return;
        }

        while (this.experiencia >= XP_POR_NIVEL && this.nivel < MAX_NIVEL) {
            this.experiencia -= XP_POR_NIVEL;
            this.nivel++;
            atualizarFirmware();
        }

        if (this.nivel == MAX_NIVEL && this.experiencia > MAX_ATRIBUTO) {
            this.experiencia = MAX_ATRIBUTO;
        }
    }
    
    protected void validarAtivo() throws AndroideDesativadoException {  
        if (!isAtivo()) {
            throw new AndroideDesativadoException(
                "O androide " + this.nome + " está desativado (Integridade = 0) e não pode executar ações."
            );
        }
    }
    
    public int getModificadorNivel() { //altera consumo, xp e afins dependendo do nivel do androide
        return this.nivel / 10;
    }
    
    protected void consumirRecursos(int custoBateria, int custoLubrificacao, int custoEstabilidade) {
        int modificador = getModificadorNivel();
        int gastoBat = (custoBateria > 0) ? (custoBateria + modificador) : 0;
        int gastoLub = (custoLubrificacao > 0) ? (custoLubrificacao + modificador) : 0;
        int gastoEst = (custoEstabilidade > 0) ? (custoEstabilidade + modificador) : 0;

        this.bateria = limitarAtributo(this.bateria - gastoBat);
        this.lubrificacao = limitarAtributo(this.lubrificacao - gastoLub);
        this.estabilidade = limitarAtributo(this.estabilidade - gastoEst);
        recalcularIntegridade();
    }
    
    protected void aplicarDesgasteDireto(int perdaBateria, int perdaLubrificacao, int perdaEstabilidade) {
        this.bateria = limitarAtributo(this.bateria - Math.max(0, perdaBateria));
        this.lubrificacao = limitarAtributo(this.lubrificacao - Math.max(0, perdaLubrificacao));
        this.estabilidade = limitarAtributo(this.estabilidade - Math.max(0, perdaEstabilidade));
        recalcularIntegridade();
    }
    
    protected void recuperarAtributos(int ganhoBateria, int ganhoLubrificacao, int ganhoEstabilidade) {
        
        if (!isAtivo()) return;  //robo desativado não pode se recuperar
        
        this.bateria = limitarAtributo(this.bateria + Math.max(0, ganhoBateria));
        this.lubrificacao = limitarAtributo(this.lubrificacao + Math.max(0, ganhoLubrificacao));
        this.estabilidade = limitarAtributo(this.estabilidade + Math.max(0, ganhoEstabilidade));
        recalcularIntegridade();
    }
    
    protected void ganharExperiencia(int xpBase) {
        if (this.nivel >= MAX_NIVEL) {
            this.experiencia = MAX_ATRIBUTO;
            return;
        }
        int xpLiquida = Math.max(0, xpBase - getModificadorNivel());
        this.experiencia += xpLiquida;
        verificarSubidaNivel();
    }
    
    protected void registrarAtividade(String nomeAtividade) {
        this.ultimaAtividade = nomeAtividade;
    }
    
    
    public void treinarNoCircuito() throws AndroideDesativadoException, AtividadeInvalidaException {
        validarAtivo();
        if (this.integridade <= 40) {
            throw new AtividadeInvalidaException("Requisito não atendido: Integridade deve ser maior que 40.");
        }
        if (this.bateria < 20) {
            throw new AtividadeInvalidaException("Requisito não atendido: Bateria deve ser maior ou igual a 20.");
        }
        if (this.lubrificacao < 20) {
            throw new AtividadeInvalidaException("Requisito não atendido: Lubrificação deve ser maior ou igual a 20.");
        }

        executarTreinoCircuito();
        registrarAtividade("TREINAR_CIRCUITO");
    }
    
    public void mapearSetor() throws AndroideDesativadoException, AtividadeInvalidaException {
        validarAtivo();
        if (this.integridade <= 20) {
            throw new AtividadeInvalidaException("Requisito não atendido: Integridade deve ser maior que 20.");
        }
        if (this.bateria < 15) {
            throw new AtividadeInvalidaException("Requisito não atendido: Bateria deve ser maior ou igual a 15.");
        }
        if (this.lubrificacao < 15) {
            throw new AtividadeInvalidaException("Requisito não atendido: Lubrificação deve ser maior ou igual a 15.");
        }

        executarMapeamentoSetor();
        registrarAtividade("MAPEAR_SETOR");
    }
    
    public void executarDiagnostico() throws AndroideDesativadoException, AtividadeInvalidaException {
        validarAtivo();
        if (this.integridade <= 20) {
            throw new AtividadeInvalidaException("Requisito não atendido: Integridade deve ser maior que 20.");
        }
        if (this.bateria < 50) {
            throw new AtividadeInvalidaException("Requisito não atendido: Bateria deve ser maior ou igual a 50.");
        }
        if (this.lubrificacao < 50) {
            throw new AtividadeInvalidaException("Requisito não atendido: Lubrificação deve ser maior ou igual a 50.");
        }

        executarRotinaDiagnostico();
        registrarAtividade("EXECUTAR_DIAGNOSTICO");
    }
    
    public void lubrificar(Insumo insumo) throws AndroideDesativadoException, AtividadeInvalidaException {
        validarAtivo();
        if (insumo == null) {
            throw new AtividadeInvalidaException("Insumo inválido para lubrificação.");
        }
        if (this.lubrificacao >= 90) {
            throw new AtividadeInvalidaException("Requisito não atendido: Lubrificação deve ser menor que 90.");
        }

        recuperarAtributos(0, insumo.getBonusLubrificacao(), 0);
        registrarAtividade("LUBRIFICAR");
    }
    
    public void recarregar() throws AndroideDesativadoException, AtividadeInvalidaException {
        validarAtivo();
        if (this.bateria >= 90) {
            throw new AtividadeInvalidaException("Requisito não atendido: Bateria deve ser menor que 90.");
        }
        if ("RECARREGAR".equals(this.ultimaAtividade)) {
            throw new AtividadeInvalidaException(
                "O androide não pode recarregar duas vezes seguidas. Realize outra atividade antes."
            );
        }

        executarRecarga();
        registrarAtividade("RECARREGAR");
    }
    
    public EstadoIntegridade getEstadoIntegridade() {
        if (this.integridade == 0) {
            return EstadoIntegridade.DESATIVADO;
        }
        if (this.integridade < 40) {
            return EstadoIntegridade.CRITICO;
        }
        if (this.integridade <= 70) {
            return EstadoIntegridade.ATENCAO;
        }
        return EstadoIntegridade.OPERACIONAL;
    }
    
    public EstadoBateria getEstadoBateria() {
        return (this.bateria < 50) ? EstadoBateria.BATERIA_BAIXA : EstadoBateria.CARREGADO;
    }
    
    public EstadoLubrificacao getEstadoLubrificacao() {
        return (this.lubrificacao < 50) ? EstadoLubrificacao.RESSECADO : EstadoLubrificacao.LUBRIFICADO;
    }
    
    public EstadoEstabilidade getEstadoEstabilidade() {
        return (this.estabilidade < 50) ? EstadoEstabilidade.INSTAVEL : EstadoEstabilidade.ESTAVEL;
    }
    
    public String exibirInformacoes() {
        return String.format(
            "Nome: %s | Modelo: %s | Idade: %d | Nível: %d | Experiência: %d | " +
            "Bateria: %d | Lubrificação: %d | Estabilidade: %d | Integridade: %d",
            this.nome, getNomeModelo(), this.idade, this.nivel, this.experiencia,
            this.bateria, this.lubrificacao, this.estabilidade, this.integridade
        );
    }
    
    public String exibirEstadoAtual() {
        return String.format(
            "Androide: %s (%s) -> Integridade: %s | Bateria: %s | Lubrificação: %s | Estabilidade: %s",
            this.nome, getNomeModelo(),
            getEstadoIntegridade(), getEstadoBateria(),
            getEstadoLubrificacao(), getEstadoEstabilidade()
        );
    }
    
    public void disputarCompeticao() throws AndroideDesativadoException, AtividadeInvalidaException {
        validarAtivo();
        if (this.integridade <= 40) {
            throw new AtividadeInvalidaException("Requisito não atendido: Integridade deve ser maior que 40.");
        }
        if (this.bateria < 50) {
            throw new AtividadeInvalidaException("Requisito não atendido: Bateria deve ser maior ou igual a 50.");
        }
        if (this.lubrificacao < 50) {
            throw new AtividadeInvalidaException("Requisito não atendido: Lubrificação deve ser maior ou igual a 50.");
        }
        if (this.nivel <= 0 || this.nivel % 15 != 0) {
            throw new AtividadeInvalidaException(
                "Requisito não atendido: O nível deve ser múltiplo de 15 e maior que zero (15, 30, 45...)."
            );
        }
        if (this.competicoesDisputadas.contains(this.nivel)) {
            throw new AtividadeInvalidaException(
                "O androide já disputou a competição da categoria de nível " + this.nivel + "."
            );
        }

        this.competicoesDisputadas.add(this.nivel);
        executarCompeticao();
        registrarAtividade("COMPETICAO");
    }
    
    public void sofrerDesgasteTurno() {
        if (isAtivo()) {
            aplicarDesgasteNatural();
        }
    }
    
    protected abstract void executarTreinoCircuito();
    protected abstract void executarMapeamentoSetor();
    protected abstract void executarRotinaDiagnostico();
    protected abstract void executarRecarga();
    protected abstract void executarCompeticao();
    protected abstract void atualizarFirmware();
    protected abstract void aplicarDesgasteNatural();
    public abstract String getNomeModelo();
    
    public String getNome() {
        return this.nome;
    }
    
    public int getIdade() {
        return this.idade;
    }

    public int getNivel() {
        return this.nivel;
    }

    public int getExperiencia() {
        return this.experiencia;
    }

    public int getBateria() {
        return this.bateria;
    }

    public int getLubrificacao() {
        return this.lubrificacao;
    }

    public int getEstabilidade() {
        return this.estabilidade;
    }

    public int getIntegridade() {
        return this.integridade;
    }
    
    @Override
    public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false; // Falcao != FalcaoOrbital
    Androide outro = (Androide) o;
    return idade == outro.idade && nivel == outro.nivel && experiencia == outro.experiencia
        && bateria == outro.bateria && lubrificacao == outro.lubrificacao
        && estabilidade == outro.estabilidade && nome.equals(outro.nome);
    }

    @Override
    public int hashCode() {
    return Objects.hash(getClass(), nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
    }
    
    
    
}
