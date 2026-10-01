package org.example.chess.pieces;

import org.example.chess.Piece;

public class Queen extends Piece {

    public Queen(boolean black) {
        super(black);
    }

    @Override
    public String toString() {
        return (super.black)?"\u001B[35mQ\u001B[0m":"\u001B[33mQ\u001B[0m";
    }
}
