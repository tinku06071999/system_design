package Practice.TicTacToi;

public enum Piece {
    X("X"),
    O("O");

    private final String pieceType;

    Piece(String pieceType) {
        this.pieceType = pieceType;
    }

    public String getPieceType() {
        return pieceType;
    }

}
