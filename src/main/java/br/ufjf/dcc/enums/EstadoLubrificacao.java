/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.enums;

/**
 *
 * @author Miguel Ríspoli de Oliveira de Freitas (202565072AC)
 */
public enum EstadoLubrificacao{
    
    RESSECADO("Ressecado"),
    LUBRIFICADO("Lubrificado");

    private final String descricao;

    EstadoLubrificacao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public static EstadoLubrificacao calcular(int lubrificacao) {
        if (lubrificacao < 50) {
            return RESSECADO;
        } else {
            return LUBRIFICADO;
        }
    }
}
