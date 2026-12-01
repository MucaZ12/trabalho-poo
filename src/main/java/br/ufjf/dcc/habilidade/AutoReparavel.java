/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.ufjf.dcc.habilidade;

import br.ufjf.dcc.excecao.AndroideDesativadoException;

/**
 *
 * @author Murilo de Paiva Cazarim (202565074AC)
 */
public interface AutoReparavel {
    public void executarAutoReparo()throws AndroideDesativadoException;
}
