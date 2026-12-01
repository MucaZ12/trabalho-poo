/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.enums;

/**
 *
 * @author Miguel Ríspoli de Oliveira de Freitas (202565072AC)
 */
public enum EstadoEstabilidade {
    
    INSTAVEL("Instável"),
    ESTAVEL("Estável");
    
    private final String descricao;

    EstadoEstabilidade(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public static EstadoEstabilidade calcular(int estabilidade) {
        if (estabilidade < 50) {
            return INSTAVEL;
        } else {
            return ESTAVEL;
        }
    }
}
