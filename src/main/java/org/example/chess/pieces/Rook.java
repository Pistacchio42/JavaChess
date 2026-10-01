package org.example.chess.pieces;

import org.example.chess.Piece;

public class Rook extends Piece {

    public Rook(boolean black) {
        super(black);
    }

    @Override
    public String toString() {
        return (super.black)?"\u001B[35mr\u001B[0m":"\u001B[33mr\u001B[0m";
    }

    @Override
    public boolean legalPosition(int modX, int modY) {
        //mossa legale della Torre
        return (modX== super.x) != (modY == super.y);
    }
}
