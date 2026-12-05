/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufjf.dcc.io;

import br.ufjf.dcc.almoxarifado.Almoxarifado;
import br.ufjf.dcc.almoxarifado.Insumo;
import br.ufjf.dcc.androide.Androide;
import br.ufjf.dcc.oficina.Oficina;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Murilo de Paiva Cazarim (202565074AC)
 */
public class EscritorCSV {

    private static final String SEPARADOR = ";";
    private static final String PASTA_SAIDA = "saida";
    private static final DateTimeFormatter FORMATO_DATA_HORA =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    /**
     * Exporta todos os androides cadastrados na frota para um novo arquivo CSV
     * no mesmo formato de entrada, permitindo reimportação futura.
     *
     * @param frota Lista de androides atuais da oficina.
     * @return Caminho do arquivo CSV gerado.
     * @throws IOException Caso ocorra erro de escrita em disco.
     */
    public static Path exportarAndroides(List<Androide> frota) throws IOException {
        Path arquivo = gerarCaminhoUnico("androides");

        try (BufferedWriter escritor = Files.newBufferedWriter(arquivo, StandardCharsets.UTF_8)) {
            escritor.write("modelo;nome;idade;nivel;experiencia;bateria;lubrificacao;estabilidade");
            escritor.newLine();

            for (Androide androide : frota) {
                String linha = String.join(SEPARADOR,
                        androide.getNomeModelo(),
                        androide.getNome(),
                        String.valueOf(androide.getIdade()),
                        String.valueOf(androide.getNivel()),
                        String.valueOf(androide.getExperiencia()),
                        String.valueOf(androide.getBateria()),
                        String.valueOf(androide.getLubrificacao()),
                        String.valueOf(androide.getEstabilidade())
                );
                escritor.write(linha);
                escritor.newLine();
            }
        }

        return arquivo;
    }

    /**
     * Exporta os indicadores globais e o estado atual do almoxarifado para CSV.
     *
     * @param oficina Instância da oficina contendo os dados consolidados.
     * @return Caminho do arquivo CSV gerado.
     * @throws IOException Caso ocorra erro de escrita em disco.
     */
    public static Path exportarEstatisticas(Oficina oficina) throws IOException {
        Path arquivo = gerarCaminhoUnico("estatisticas");

        try (BufferedWriter escritor = Files.newBufferedWriter(arquivo, StandardCharsets.UTF_8)) {
            escritor.write("indicador;valor");
            escritor.newLine();

            escreverLinhaEstatistica(escritor, "Total de androides criados",
                    String.valueOf(oficina.getTotalAndroidesCriados()));
            escreverLinhaEstatistica(escritor, "Androides ativos",
                    String.valueOf(oficina.getQuantidadeAtivos()));
            escreverLinhaEstatistica(escritor, "Androides desativados",
                    String.valueOf(oficina.getQuantidadeDesativados()));
            escreverLinhaEstatistica(escritor, "Turno atual",
                    String.valueOf(oficina.getTurnoAtual()));
            escreverLinhaEstatistica(escritor, "Unidades de tempo no turno",
                    String.valueOf(oficina.getUnidadesTempoNoTurno()));

            Androide maiorNivel = oficina.getAndroideMaiorNivel();
            String textoMaior = (maiorNivel != null)
                    ? maiorNivel.getNome() + " (Nível " + maiorNivel.getNivel() + ")"
                    : "Nenhum";
            escreverLinhaEstatistica(escritor, "Androide com maior nível", textoMaior);

            Androide menorNivel = oficina.getAndroideMenorNivel();
            String textoMenor = (menorNivel != null)
                    ? menorNivel.getNome() + " (Nível " + menorNivel.getNivel() + ")"
                    : "Nenhum";
            escreverLinhaEstatistica(escritor, "Androide com menor nível", textoMenor);

            for (Map.Entry<String, Integer> entrada : oficina.getQuantidadePorModelo().entrySet()) {
                escreverLinhaEstatistica(escritor,
                        "Modelo " + entrada.getKey(),
                        String.valueOf(entrada.getValue()));
            }

            Almoxarifado almoxarifado = oficina.getAlmoxarifado();
            for (Insumo insumo : Insumo.values()) {
                escreverLinhaEstatistica(escritor,
                        "Estoque " + insumo.name(),
                        String.valueOf(almoxarifado.getQuantidade(insumo)));
            }
        }

        return arquivo;
    }

    private static void escreverLinhaEstatistica(BufferedWriter escritor, String indicador, String valor)
            throws IOException {
        escritor.write(indicador + SEPARADOR + valor);
        escritor.newLine();
    }

    /**
     * Garante a criação da pasta saida/ e gera um nome único com data e hora,
     * acrescentando sufixo (_2, _3...) caso já exista arquivo no mesmo segundo.
     */
    private static Path gerarCaminhoUnico(String prefixo) throws IOException {
        Path diretorio = Paths.get(PASTA_SAIDA);
        if (!Files.exists(diretorio)) {
            Files.createDirectories(diretorio);
        }

        String timestamp = LocalDateTime.now().format(FORMATO_DATA_HORA);
        String nomeBase = prefixo + "_" + timestamp;
        Path arquivo = diretorio.resolve(nomeBase + ".csv");

        int sufixo = 2;
        while (Files.exists(arquivo)) {
            arquivo = diretorio.resolve(nomeBase + "_" + sufixo + ".csv");
            sufixo++;
        }

        return arquivo;
    }
}