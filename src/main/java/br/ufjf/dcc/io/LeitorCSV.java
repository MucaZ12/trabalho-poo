/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.io;

import br.ufjf.dcc.almoxarifado.Almoxarifado;
import br.ufjf.dcc.almoxarifado.Insumo;
import br.ufjf.dcc.androide.*;
import br.ufjf.dcc.oficina.Oficina;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 *
 * @author Murilo de Paiva Cazarim (202565074AC)
 */
public class LeitorCSV {

    private static final String SEPARADOR = ";";

    /**
     * Lê um arquivo CSV de androides e cadastra os válidos na oficina.
     * @param caminho
     * @param oficina
     */
    public static void carregarAndroides(Path caminho, Oficina oficina){
        if (!Files.exists(caminho)) {
            System.out.println("Aviso: Arquivo não encontrado em " + caminho);
            return;
        }

        try (BufferedReader leitor = Files.newBufferedReader(caminho, StandardCharsets.UTF_8)) {
            String linha = leitor.readLine(); // Pula o cabeçalho
            int numeroLinha = 1;

            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] colunas = linha.split(SEPARADOR, -1);
                if (colunas.length != 8) {
                    System.out.println("Linha " + numeroLinha + " ignorada: quantidade de colunas inválida (" + colunas.length + ").");
                    continue;
                }

                try {
                    String modelo = colunas[0].trim().toUpperCase();
                    String nome = colunas[1].trim();
                    int idade = Integer.parseInt(colunas[2].trim());
                    int nivel = Integer.parseInt(colunas[3].trim());
                    int experiencia = Integer.parseInt(colunas[4].trim());
                    int bateria = Integer.parseInt(colunas[5].trim());
                    int lubrificacao = Integer.parseInt(colunas[6].trim());
                    int estabilidade = Integer.parseInt(colunas[7].trim());

                    Androide androide = criarAndroidePorModelo(
                        modelo, nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade
                    );

                    boolean adicionado = oficina.cadastrarAndroide(androide);
                    if (!adicionado) {
                        System.out.println("Linha " + numeroLinha + " ignorada: androide duplicado (" + nome + ").");
                    }

                } catch (IllegalArgumentException e) {
                    // Captura tanto NumberFormatException quanto validações de faixa/modelo
                    System.out.println("Linha " + numeroLinha + " ignorada: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo de androides: " + e.getMessage());
        }
    }

    /**
     * Lê o arquivo CSV de estoque e preenche as quantidades iniciais no almoxarifado.
     * @param caminho
     * @param almoxarifado
     */
    public static void carregarEstoque(Path caminho, Almoxarifado almoxarifado) {
        if (!Files.exists(caminho)) {
            System.out.println("Aviso: Arquivo de estoque não encontrado em " + caminho);
            return;
        }

        try (BufferedReader leitor = Files.newBufferedReader(caminho, StandardCharsets.UTF_8)) {
            String linha = leitor.readLine(); // Pula o cabeçalho
            int numeroLinha = 1;

            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] colunas = linha.split(SEPARADOR, -1);
                if (colunas.length != 2) {
                    System.out.println("Linha " + numeroLinha + " ignorada (estoque): quantidade de colunas inválida.");
                    continue;
                }

                try {
                    String nomeInsumo = colunas[0].trim().toUpperCase();
                    int quantidade = Integer.parseInt(colunas[1].trim());

                    if (quantidade < 0) {
                        System.out.println("Linha " + numeroLinha + " ignorada (estoque): quantidade negativa.");
                        continue;
                    }

                    Insumo insumo = Insumo.valueOf(nomeInsumo);
                    almoxarifado.definirQuantidade(insumo, quantidade);

                } catch (IllegalArgumentException e) {
                    System.out.println("Linha " + numeroLinha + " ignorada (estoque): insumo ou número inválido.");
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo de estoque: " + e.getMessage());
        }
    }

    private static Androide criarAndroidePorModelo(String modelo, String nome, int idade, int nivel,
                                                    int experiencia, int bateria, int lubrificacao, int estabilidade) {
        return switch (modelo) {
            case "FALCAO" -> new Falcao(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case "FALCAO_ORBITAL" -> new FalcaoOrbital(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case "HOLO" -> new Holo(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case "SENTINELA" -> new Sentinela(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case "NAUTILUS" -> new Nautilus(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case "TITA" -> new Tita(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            default -> throw new IllegalArgumentException("Modelo desconhecido (" + modelo + ").");
        };
    }
}