/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.androide;

/**
 *
 * @author Murilo de Paiva Cazarim (202565074AC)
 */
public class Sentinela extends Androide {

    public Sentinela(String nome, int idade) {
        super(nome, idade);
    }

    public Sentinela(String nome, int idade, int nivel, int experiencia,
                     int bateria, int lubrificacao, int estabilidade) {
        super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
    }

    @Override
    protected void executarTreinoCircuito() {
        consumirRecursos(10, 10, 0);
        ganharExperiencia(25);
    }

    @Override
    protected void executarMapeamentoSetor() {
        consumirRecursos(5, 5, 0);
        recuperarAtributos(0, 0, 5);
        ganharExperiencia(15);
    }

    @Override
    protected void executarRotinaDiagnostico() {
        consumirRecursos(5, 5, 0);
        recuperarAtributos(0, 0, 15);
    }

    @Override
    protected void executarRecarga() {
        recuperarAtributos(20, 0, 0);
    }

    @Override
    protected void executarCompeticao() {
        consumirRecursos(15, 15, 0);
        recuperarAtributos(0, 0, 5);
        ganharExperiencia(50);
    }

    @Override
    protected void atualizarFirmware() {
        recuperarAtributos(0, 5, 0);
    }

    @Override
    protected void aplicarDesgasteNatural() {
        aplicarDesgasteDireto(2, 2, 2);
    }

    @Override
    public String getNomeModelo() {
        return "SENTINELA";
    }
}
