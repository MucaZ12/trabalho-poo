/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.enums;

/**
 *
 * @author Miguel Ríspoli de Oliveira de Freitas (202565072AC)
 */
public enum EstadoIntegridade {
    
    OPERACIONAL("Operacional"),
    ATENCAO("Atenção"),
    CRITICO("Crítico"),
    DESATIVADO("Desativado");
    
    private final String descricao;
    
    EstadoIntegridade(String descricao) {
        this.descricao = descricao;
    }
    public String getDescricao() {
        return descricao;
    }
    
    public static EstadoIntegridade calcular(int integridade) {
        if (integridade <= 0) {
            return DESATIVADO;
        } else if (integridade < 40) {
            return CRITICO;
        } else if (integridade <= 70) {
            return ATENCAO;
        } else {
            return OPERACIONAL;
        }
    }
}
