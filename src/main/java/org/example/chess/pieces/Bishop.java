package org.example.chess.pieces;

import org.example.chess.Piece;

public class Bishop extends Piece {

    public Bishop(boolean black) {
        super(black);
    }

    @Override
    public String toString() {
        return (super.black)?"\u001B[35mb\u001B[0m":"\u001B[33mb\u001B[0m";
    }
}
