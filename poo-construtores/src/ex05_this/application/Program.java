package ex05_this.application;

import ex05_this.entities.ChessMatch;
import ex05_this.entities.King;

/**
 * Exemplo 5 - Palavra this.
 * 1) Diferenciar atributos de variáveis locais (this.name = name).
 * 2) Passar o próprio objeto como argumento (new King(board, Color.WHITE, this)).
 */
public class Program {

    public static void main(String[] args) {

        ChessMatch match = new ChessMatch("Partida #1");

        King whiteKing = match.getBoard().piece('e', 1);
        King blackKing = match.getBoard().piece('e', 8);

        System.out.println("Peça em e1: " + whiteKing);
        System.out.println("Peça em e8: " + blackKing);
        System.out.println();
        System.out.println("Partida do rei branco: " + whiteKing.getChessMatch());
        System.out.println("É o mesmo objeto da partida criada? " + (whiteKing.getChessMatch() == match));
        System.out.println("O rei preto aponta para a mesma partida? " + (blackKing.getChessMatch() == match));
    }
}
