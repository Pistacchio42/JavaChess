package org.example.chess.pieces;

import org.example.chess.Piece;

public class Knight extends Piece {

    public Knight(boolean black) {
        super(black);
    }

    @Override
    public String toString() {
        return (super.black)?"\u001B[35mk\u001B[0m":"\u001B[33mk\u001B[0m";
    }


}
