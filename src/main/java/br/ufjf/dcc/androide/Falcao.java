/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.androide;

import br.dcc.ufjf.habilidade.Voador;
import br.ufjf.dcc.excecao.*;

/**
 *
 * @author Murilo de Paiva Cazarim (202565074AC)
 */
public class Falcao extends Androide implements Voador{
    
    public Falcao(String nome, int idade) {
        super(nome, idade);
    }

    public Falcao(String nome, int idade, int nivel, int experiencia, int bateria, int lubrificacao, int estabilidade, int integridade) {
        super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade, integridade);
    }

    @Override
    public void voar() throws AndroideDesativadoException {
        validarAtivo();
        recuperarAtributos(0, 0, 10);
        registrarAtividade("VOAR");
    }
    
    @Override
    public String getNomeModelo() {
        return "FALCAO";
    }

    @Override
    protected void executarTreinoCircuito() {
        consumirRecursos(25, 15, 0);
        ganharExperiencia(45);
    }

    @Override
    protected void executarMapeamentoSetor() {
        consumirRecursos(15, 10, 0);
        recuperarAtributos(0, 0, 5);
        ganharExperiencia(25);
    }

    @Override
    protected void executarRotinaDiagnostico() {
        consumirRecursos(10, 5, 0);
        recuperarAtributos(0, 0, 20);
    }

    @Override
    protected void executarRecarga() {
        recuperarAtributos(30, 0, 0);
    }

    @Override
    protected void executarCompeticao() {
        consumirRecursos(30, 20, 0);
        recuperarAtributos(0, 0, 10);
        ganharExperiencia(70);
    }

    @Override
    protected void atualizarFirmware() {
        recuperarAtributos(5, 0, 0);
    }

    @Override
    protected void aplicarDesgasteNatural() {
        aplicarDesgasteDireto(5, 4, 2);
    }

    
    
}
