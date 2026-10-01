package org.example.chess.pieces;

import org.example.chess.Piece;
import org.example.chess.PieceName;

public class King extends Piece {

    public King(boolean black) {
        super(black);
    }

    @Override
    public String toString() {
        return (super.black)?"\u001B[35mK\u001B[0m":"\u001B[33mK\u001B[0m";
    }
}
