/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.excecao;

/**
 *
 * @author Murilo de Paiva Cazarim (202565074AC)
 */
public class OficinaException extends Exception {

    public OficinaException(String mensagem) {
        super(mensagem);
    }

    public OficinaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
