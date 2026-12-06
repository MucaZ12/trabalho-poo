package br.ufjf.dcc.excecao;

/**
 * Lançada quando uma linha de arquivo CSV possui formato incorreto,
 * modelo/insumo desconhecido ou valores numéricos fora dos limites permitidos.
 *
 * @author Murilo de Paiva Cazarim (202565074AC)
 */
public class LinhaCSVInvalidaException extends OficinaException {

    public LinhaCSVInvalidaException(String mensagem) {
        super(mensagem);
    }
}