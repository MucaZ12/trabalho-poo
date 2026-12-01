/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.androide;

import br.ufjf.dcc.excecao.*;
import br.ufjf.dcc.habilidade.Submersivel;

/**
 *
 * @author Murilo de Paiva Cazarim (202565074AC)
 */
public class Nautilus extends Androide implements Submersivel {

    public Nautilus(String nome, int idade) {
        super(nome, idade);
    }

    public Nautilus(String nome, int idade, int nivel, int experiencia,
                    int bateria, int lubrificacao, int estabilidade) {
        super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
    }

    @Override
    protected void executarTreinoCircuito() {
        consumirRecursos(15, 15, 0);
        ganharExperiencia(35);
    }

    @Override
    protected void executarMapeamentoSetor() {
        consumirRecursos(10, 10, 0);
        recuperarAtributos(0, 0, 5);
        ganharExperiencia(20);
    }

    @Override
    protected void executarRotinaDiagnostico() {
        consumirRecursos(10, 5, 0);
        recuperarAtributos(0, 0, 25);
    }

    @Override
    protected void executarRecarga() {
        recuperarAtributos(35, 0, 0);
    }

    @Override
    protected void executarCompeticao() {
        consumirRecursos(20, 20, 0);
        recuperarAtributos(0, 0, 10);
        ganharExperiencia(60);
    }

    @Override
    protected void atualizarFirmware() {
        recuperarAtributos(3, 0, 3);
    }

    @Override
    protected void aplicarDesgasteNatural() {
        aplicarDesgasteDireto(4, 3, 2);
    }

    @Override
    public void submergir() throws AndroideDesativadoException {
        validarAtivo();
        recuperarAtributos(0, 0, 10);
        registrarAtividade("SUBMERGIR");
    }

    @Override
    public String getNomeModelo() {
        return "NAUTILUS";
    }
}
