package br.ufjf.dcc.io;

import br.ufjf.dcc.almoxarifado.Almoxarifado;
import br.ufjf.dcc.almoxarifado.Insumo;
import br.ufjf.dcc.androide.*;
import br.ufjf.dcc.excecao.LinhaCSVInvalidaException;
import br.ufjf.dcc.excecao.OficinaException;
import br.ufjf.dcc.oficina.Oficina;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Realiza a leitura e validação dos arquivos CSV de entrada (UTF-8),
 * ignorando linhas inválidas com aviso detalhado no console.
 *
 * @author Miguel Ríspoli de Oliveira de Freitas (202565072AC)
 */
public class LeitorCSV {

    private static final String SEPARADOR = ";";
    private static final int MIN_ATRIBUTO = 0;
    private static final int MAX_ATRIBUTO = 99;

    public static void carregarAndroides(Path caminho, Oficina oficina) {
        if (!Files.exists(caminho)) {
            System.out.println("Aviso: Arquivo não encontrado em " + caminho);
            return;
        }

        try (BufferedReader leitor = Files.newBufferedReader(caminho, StandardCharsets.UTF_8)) {
            String linha = leitor.readLine(); // Ignora o cabeçalho
            int numeroLinha = 1;

            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                if (linha.trim().isEmpty()) {
                    continue;
                }

                try {
                    Androide androide = parsearLinhaAndroide(linha);
                    boolean cadastrado = oficina.cadastrarAndroide(androide);
                    if (!cadastrado) {
                        throw new LinhaCSVInvalidaException(
                            "androide duplicado (" + androide.getNome() + ")."
                        );
                    }
                } catch (OficinaException e) {
                    System.out.println("Linha " + numeroLinha + " ignorada: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Erro de leitura no arquivo de androides: " + e.getMessage());
        }
    }

    private static Androide parsearLinhaAndroide(String linha) throws LinhaCSVInvalidaException {
        String[] colunas = linha.split(SEPARADOR, -1);
        if (colunas.length != 8) {
            throw new LinhaCSVInvalidaException(
                "quantidade de colunas inválida (esperado 8, encontrado " + colunas.length + ")."
            );
        }

        String modelo = colunas[0].trim().toUpperCase();
        String nome = colunas[1].trim();
        if (nome.isEmpty()) {
            throw new LinhaCSVInvalidaException("o nome do androide não pode ser vazio.");
        }

        int idade = parsearInteiro(colunas[2], "idade");
        if (idade < 0) {
            throw new LinhaCSVInvalidaException("idade não pode ser negativa (" + idade + ").");
        }

        int nivel = parsearAtributoLimitado(colunas[3], "nível");
        int experiencia = parsearAtributoLimitado(colunas[4], "experiência");
        int bateria = parsearAtributoLimitado(colunas[5], "bateria");
        int lubrificacao = parsearAtributoLimitado(colunas[6], "lubrificação");
        int estabilidade = parsearAtributoLimitado(colunas[7], "estabilidade");

        return switch (modelo) {
            case "FALCAO" -> new Falcao(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case "FALCAO_ORBITAL" -> new FalcaoOrbital(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case "HOLO" -> new Holo(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case "SENTINELA" -> new Sentinela(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case "NAUTILUS" -> new Nautilus(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case "TITA" -> new Tita(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            default -> throw new LinhaCSVInvalidaException("modelo desconhecido ('" + modelo + "').");
        };
    }

    public static void carregarEstoque(Path caminho, Almoxarifado almoxarifado) {
        if (!Files.exists(caminho)) {
            System.out.println("Aviso: Arquivo de estoque não encontrado em " + caminho);
            return;
        }

        try (BufferedReader leitor = Files.newBufferedReader(caminho, StandardCharsets.UTF_8)) {
            String linha = leitor.readLine(); // Ignora o cabeçalho
            int numeroLinha = 1;

            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                if (linha.trim().isEmpty()) {
                    continue;
                }

                try {
                    parsearLinhaEstoque(linha, almoxarifado);
                } catch (LinhaCSVInvalidaException e) {
                    System.out.println("Linha " + numeroLinha + " ignorada (estoque): " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Erro de leitura no arquivo de estoque: " + e.getMessage());
        }
    }

    private static void parsearLinhaEstoque(String linha, Almoxarifado almoxarifado)
            throws LinhaCSVInvalidaException {
        String[] colunas = linha.split(SEPARADOR, -1);
        if (colunas.length != 2) {
            throw new LinhaCSVInvalidaException(
                "quantidade de colunas inválida (esperado 2, encontrado " + colunas.length + ")."
            );
        }

        String nomeInsumo = colunas[0].trim().toUpperCase();
        Insumo insumo;
        try {
            insumo = Insumo.valueOf(nomeInsumo);
        } catch (IllegalArgumentException e) {
            throw new LinhaCSVInvalidaException("insumo desconhecido ('" + nomeInsumo + "').");
        }

        int quantidade = parsearInteiro(colunas[1], "quantidade");
        if (quantidade < 0) {
            throw new LinhaCSVInvalidaException("quantidade não pode ser negativa (" + quantidade + ").");
        }

        almoxarifado.definirQuantidade(insumo, quantidade);
    }

    private static int parsearInteiro(String texto, String nomeCampo) throws LinhaCSVInvalidaException {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new LinhaCSVInvalidaException(
                "valor numérico mal formatado no campo '" + nomeCampo + "' ('" + texto.trim() + "')."
            );
        }
    }

    private static int parsearAtributoLimitado(String texto, String nomeCampo) throws LinhaCSVInvalidaException {
        int valor = parsearInteiro(texto, nomeCampo);
        if (valor < MIN_ATRIBUTO || valor > MAX_ATRIBUTO) {
            throw new LinhaCSVInvalidaException(
                "valor fora dos limites (0 a 99) no campo '" + nomeCampo + "': " + valor + "."
            );
        }
        return valor;
    }
}