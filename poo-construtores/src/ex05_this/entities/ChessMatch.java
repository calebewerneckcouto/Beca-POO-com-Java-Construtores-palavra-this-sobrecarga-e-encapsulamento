package ex05_this.entities;

/**
 * Uso do "this" para passar o PRÓPRIO objeto como argumento
 * na chamada de um método ou construtor.
 */
public class ChessMatch {

    private final String name;
    private final Board board;

    public ChessMatch(String name) {
        this.name = name;          // uso 1: diferenciar atributo de parâmetro
        this.board = new Board();
        initialSetup();
    }

    private void placeNewPiece(char column, int row, King piece) {
        board.placePiece(piece, column, row);
    }

    private void initialSetup() {
        // uso 2: "this" = esta partida, passada para o construtor do King
        placeNewPiece('e', 1, new King(board, Color.WHITE, this));
        placeNewPiece('e', 8, new King(board, Color.BLACK, this));
    }

    public Board getBoard() {
        return board;
    }

    @Override
    public String toString() {
        return "ChessMatch " + name;
    }
}
