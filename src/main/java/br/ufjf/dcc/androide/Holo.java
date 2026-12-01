/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.androide;

import br.ufjf.dcc.excecao.*;
import br.ufjf.dcc.habilidade.Holografico;

/**
 *
 * @author Murilo de Paiva Cazarim (202565074AC)
 */
public class Holo extends Androide implements Holografico {

    public Holo(String nome, int idade) {
        super(nome, idade);
    }

    public Holo(String nome, int idade, int nivel, int experiencia,
                int bateria, int lubrificacao, int estabilidade) {
        super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
    }

    @Override
    protected void executarTreinoCircuito() {
        consumirRecursos(25, 10, 0);
        ganharExperiencia(35);
    }

    @Override
    protected void executarMapeamentoSetor() {
        consumirRecursos(20, 5, 0);
        recuperarAtributos(0, 0, 10);
        ganharExperiencia(20);
    }

    @Override
    protected void executarRotinaDiagnostico() {
        consumirRecursos(10, 5, 0);
        recuperarAtributos(0, 0, 35);
    }

    @Override
    protected void executarRecarga() {
        recuperarAtributos(40, 0, 0);
    }

    @Override
    protected void executarCompeticao() {
        consumirRecursos(35, 15, 0);
        recuperarAtributos(0, 0, 15);
        ganharExperiencia(55);
    }

    @Override
    protected void atualizarFirmware() {
        recuperarAtributos(0, 0, 5);
    }

    @Override
    protected void aplicarDesgasteNatural() {
        aplicarDesgasteDireto(8, 2, 3);
    }

    @Override
    public void progetarHolograma()throws AndroideDesativadoException {
        validarAtivo();
        recuperarAtributos(0, 0, 10);
        registrarAtividade("PROJETAR_HOLOGRAMA");
    }

    @Override
    public String getNomeModelo() {
        return "HOLO";
    }
}
