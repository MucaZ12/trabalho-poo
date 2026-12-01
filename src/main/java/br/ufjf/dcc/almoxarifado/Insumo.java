/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.almoxarifado;

/**
 *
 * @author Miguel Ríspoli de Oliveira de Freitas (202565072AC)
 */
public enum Insumo {
    
    OLEO_SINTETICO("Óleo Sintético Leve", 20),
    OLEO_AVIACAO("Óleo de Aviação", 35),
    LUBRIFICANTE_GRAFITE("Lubrificante de Grafite", 20),
    OLEO_SILICONE("Óleo de Silicone", 35),
    GRAXA_LITIO("Graxa de Lítio", 20),
    GRAXA_ALTA_PRESSAO("Graxa de Alta Pressão", 35),
    KIT_MANUTENCAO("Kit de Manutenção Completo", 50);
    
    private final String nomeExibicao;
    private final int ganhoLubrificacao;
    
    Insumo(String nomeExibicao, int ganhoLubrificacao){
        this.nomeExibicao = nomeExibicao;
        this.ganhoLubrificacao = ganhoLubrificacao;
    }
    
    public String getNomeExibicao(){
        return nomeExibicao;
    }
    public int getBonusLubrificacao(){
        return ganhoLubrificacao;
    }
}
