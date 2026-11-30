/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.androide;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author Murilo Cazarim
 */
public abstract class Androide {
    
    private static final int MIN_ATRIBUTO = 0;
    private static final int MAX_ATRIBUTO = 99;
    private static final int MAX_NIVEL = 99;
    private static final int XP_POR_NIVEL = 100;
    private static final int ATRIBUTO_INICIAL_CADASTRO = 80;
    
    private String nome, ultimaAtividade;
    
    private int idade, nivel, experiencia, bateria, lubrificacao, estabilidade, integridade;
    
    private Set<Integer> competicoesDisputadas;
    
    
    public Androide(String nome, int idade) {
        if(nome != null) {
            this.nome = nome;
        }
        
        this.idade = validarIntervalo(idade);
    }
    
    public Androide(String nome, int idade, int nivel, int experiencia, int bateria, int lubrificacao, int estabilidade, int integridade) {
        if(nome != null) { this.nome = nome; }
        
        this.idade = validarIntervalo(idade);
        this.nivel = validarIntervalo(nivel);
        this.experiencia = validarIntervalo(experiencia);
        this.bateria = validarIntervalo(bateria);
        this.lubrificacao = validarIntervalo(lubrificacao);
        this.estabilidade = validarIntervalo(estabilidade);
        this.integridade = validarIntervalo(integridade);
        this.competicoesDisputadas = new HashSet<>();
    }
    
    private int validarIntervalo(int valor) {
        if (valor < MIN_ATRIBUTO) {
            return MIN_ATRIBUTO;
        } else if (valor > MAX_ATRIBUTO) {
            return MAX_ATRIBUTO;
        }
        return valor;
    }
    
    private void recalcularIntegridade() {
        if (this.bateria == 0 || this.lubrificacao == 0 || this.estabilidade == 0) {
            this.integridade = 0;
        } else {
            this.integridade = (this.bateria + this.lubrificacao + this.estabilidade) / 3;
        }
    }
    
    public boolean isAtivo() {
        return this.integridade > 0;
    }
    
    private void verificarSubidaNivel() {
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
    
    
    
}
