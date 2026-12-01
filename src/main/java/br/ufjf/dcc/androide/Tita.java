/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.androide;

import br.ufjf.dcc.excecao.*;
import br.ufjf.dcc.habilidade.AutoReparavel;

/**
 *
 * @author Murilo de Paiva Cazarim (202565074AC)
 */
public class Tita extends Androide implements AutoReparavel {

    public Tita(String nome, int idade) {
        super(nome, idade);
    }

    public Tita(String nome, int idade, int nivel, int experiencia,
                int bateria, int lubrificacao, int estabilidade) {
        super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
    }

    @Override
    protected void executarTreinoCircuito() {
        consumirRecursos(15, 25, 0);
        ganharExperiencia(40);
    }

    @Override
    protected void executarMapeamentoSetor() {
        // Perde estabilidade em ambientes desconhecidos (sofre modificador de nível)
        consumirRecursos(10, 15, 5);
        ganharExperiencia(25);
    }

    @Override
    protected void executarRotinaDiagnostico() {
        consumirRecursos(5, 10, 0);
        recuperarAtributos(0, 0, 15);
    }

    @Override
    protected void executarRecarga() {
        recuperarAtributos(20, 0, 0);
    }

    @Override
    protected void executarCompeticao() {
        // Perde estabilidade durante competições (sofre modificador de nível)
        consumirRecursos(20, 25, 10);
        ganharExperiencia(65);
    }

    @Override
    protected void atualizarFirmware() {
        recuperarAtributos(5, 0, 0);
    }

    @Override
    protected void aplicarDesgasteNatural() {
        aplicarDesgasteDireto(3, 6, 1);
    }

    @Override
    public void executarAutoReparo() throws AndroideDesativadoException {
        validarAtivo();
        recuperarAtributos(0, 30, 0);
        registrarAtividade("EXECUTAR_AUTO_REPARO");
    }

    @Override
    public String getNomeModelo() {
        return "TITA";
    }
}
