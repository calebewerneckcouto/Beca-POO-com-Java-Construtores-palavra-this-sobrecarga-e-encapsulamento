package ex05_this.entities;

/**
 * Peça que precisa conhecer a partida da qual faz parte.
 * Essa referência é recebida no construtor (injeção de dependência).
 */
public class King {

    private final Board board;
    private final Color color;
    private final ChessMatch chessMatch;

    public King(Board board, Color color, ChessMatch chessMatch) {
        this.board = board;
        this.color = color;
        this.chessMatch = chessMatch;
    }

    public Color getColor() {
        return color;
    }

    public ChessMatch getChessMatch() {
        return chessMatch;
    }

    public Board getBoard() {
        return board;
    }

    @Override
    public String toString() {
        return "King(" + color + ")";
    }
}
