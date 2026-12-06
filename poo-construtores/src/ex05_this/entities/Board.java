package ex05_this.entities;

/**
 * Tabuleiro simplificado: só guarda as peças em uma matriz 8x8.
 */
public class Board {

    private final King[][] pieces = new King[8][8];

    public void placePiece(King piece, char column, int row) {
        pieces[8 - row][column - 'a'] = piece;
    }

    public King piece(char column, int row) {
        return pieces[8 - row][column - 'a'];
    }
}
