/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.androide;

import br.ufjf.dcc.habilidade.Autodidata;
import br.ufjf.dcc.excecao.*;

/**
 *
 * @author Murilo de Paiva Cazarim (202565074AC)
 */
public class FalcaoOrbital extends Falcao implements Autodidata{
    
    private int ultimaFaixaReforco;
    
    public FalcaoOrbital(String nome, int idade) {
        super(nome, idade);
        this.ultimaFaixaReforco = -1;
    }
    
    public FalcaoOrbital(String nome, int idade, int nivel, int experiencia, int bateria, int lubrificacao, int estabilidade) {
        
        super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
        this.ultimaFaixaReforco = -1;
        
    }
    
    @Override
    public void aprenderPorReforco() throws AndroideDesativadoException, AtividadeInvalidaException {
        validarAtivo();

        int faixaAtual = getModificadorNivel(); // 0 para 0-9, 1 para 10-19, ..., 9 para 90-99
        if (faixaAtual <= this.ultimaFaixaReforco) {
            int inicioFaixa = faixaAtual * 10;
            int fimFaixa = inicioFaixa + 9;
            throw new AtividadeInvalidaException(
                "O Falcão Orbital já utilizou o aprendizado por reforço na faixa de nível "
                + inicioFaixa + "-" + fimFaixa + "."
            );
        }

        this.ultimaFaixaReforco = faixaAtual;
        ganharExperiencia(40);
        registrarAtividade("APRENDER_POR_REFORCO");
    }
    
    @Override
    public String getNomeModelo() {
        return "FALCAO_ORBITAL";
    }
}
