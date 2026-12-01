/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.ui;

import br.ufjf.dcc.oficina.Oficina;
/**
 *
 * @author Murilo de Paiva Cazarim (202565074AC)
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Inicializando Sistema de Gestão da Oficina de Androides...");
        Oficina oficina = new Oficina();

        MenuConsole menu = new MenuConsole(oficina);
        menu.iniciar();
    }
}