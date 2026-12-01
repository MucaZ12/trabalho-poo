/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.enums;

/**
 *
 * @author Miguel Ríspoli de Oliveira de Freitas (202565072AC)
 */
public enum ModeloAndroide {
    FALCAO("Falcão"),
    HOLO("Holo"),
    SENTINELA("Sentinela"),
    NAUTILUS("Nautilus"),
    TITA("Titã"),
    FALCAO_ORBITAL("Falcão Orbital");

    private final String nomeExibicao;

    ModeloAndroide(String nomeExibicao) {
        this.nomeExibicao = nomeExibicao;
    }

    public String getNomeExibicao() {
        return nomeExibicao;
    }
}
