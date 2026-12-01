/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.ufjf.dcc.habilidade;

import br.ufjf.dcc.excecao.AndroideDesativadoException;
import br.ufjf.dcc.excecao.AtividadeInvalidaException;

/**
 *
 * @author Murilo de Paiva Cazarim (202565074AC)
 */
public interface Autodidata {
    public void aprenderPorReforco() throws AndroideDesativadoException, AtividadeInvalidaException ;
}
