/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.almoxarifado;

import java.util.EnumMap;
import java.util.Map;
import java.util.Collections;
/**
 *
 * @author Miguel Ríspoli de Oliveira de Freitas (202565072AC)
 */
public class Almoxarifado {
    
    private final Map<Insumo, Integer> estoque;
    
    public Almoxarifado(){
        this.estoque = new EnumMap<>(Insumo.class); //inicializa o almoxarifado com os insumos com valor zero
        for (Insumo insumo : Insumo.values()){
            this.estoque.put(insumo, 0);
        }
    }
    
    public int getQuantidade(Insumo insumo){ //retorna a quantidade atual daquele determinado insumo
        if(insumo == null){
            return 0;
        }
        return this.estoque.getOrDefault(insumo, 0); //o método 'getOrDefault' devolve o valor que está guardado lá.
    }   //caso não exista essa chave no Mapa, ele retorna o valor padrão informado no segundo parâmetro
    
    public void definirQuantidade(Insumo insumo, int quantidade){ //Atribui uma quantidade a um insumo
        if(insumo != null && quantidade >= 0){
            this.estoque.put(insumo, quantidade);
        }
    }
    
    public boolean retirar(Insumo insumo){
        if (insumo == null){
            return false;
        }
        int quantidadeAtual = getQuantidade(insumo);
        if(quantidadeAtual > 0){
            this.estoque.put(insumo, quantidadeAtual - 1);
            return true;
        }
        return false;
    }
    //Todo insumo com menos de 3 unidades ganha +5 unidades.
    //Insumos com 3 ou mais unidades permanecem sem alteração
    public void repor(){
        for(Insumo insumo : Insumo.values()){
            int quantidadeAtual = getQuantidade(insumo);
            if(quantidadeAtual < 3){
                this.estoque.put(insumo, quantidadeAtual + 5);
            }
        }
    }
    public Map<Insumo, Integer> getEstoque(){
        return Collections.unmodifiableMap(this.estoque); //retorna uma cópia do mapa para consultas
    }
}
