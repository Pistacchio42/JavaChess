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

    @Override
    public boolean legalPosition(int modX, int modY) {
        //mossa legale del cavallo
        /*
         * [ ][x][ ][x][ ]
         * [x][ ][ ][ ][x]
         * [ ][ ][C][ ][ ]
         * [x][ ][ ][ ][x]
         * [ ][x][ ][x][ ]
        * */
        return (modX== super.x) != (modY == super.y);
    }

}
