package org.example.chess.pieces;

import org.example.chess.Piece;

public class Pawn extends Piece {

    public Pawn(boolean black) {
        super(black);
    }

    @Override
    public String toString() {
        return (super.black)?"\u001B[35mp\u001B[0m":"\u001B[33mp\u001B[0m";
    }
}
