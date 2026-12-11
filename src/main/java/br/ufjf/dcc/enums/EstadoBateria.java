/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.enums;

/**
 *
 * @author Miguel Ríspoli de Oliveira de Freitas (202565072AC)
 */
public enum EstadoBateria {
    
    BATERIA_BAIXA("Bateria Baixa"),
    CARREGADO("Carregado");
    
    private final String descricao;

    EstadoBateria(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public static EstadoBateria calcular(int bateria) {
        if (bateria < 50) {
            return BATERIA_BAIXA;
        } else {
            return CARREGADO;
        }
    }
}
