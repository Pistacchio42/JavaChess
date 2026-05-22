package org.example.chess;

public class Space {

    enum horizontal{ A, B, C, D, E, F, G, H }

    final boolean black;
    Piece piece;
    final int Vpos;
    final horizontal Hpos;

    public Space(boolean black, int vpos, int hpos) {
        assert  vpos < 9;
        assert  vpos > 0;

        assert hpos < 9;
        assert hpos > 0;


        this.black = black;
        Vpos = vpos;
        Hpos = horizontal.values()[hpos-1];
    }

    @Override
    public String toString() {
        if (piece == null) return black? "[#]" : "[ ]";
        else return "["+piece.toString()+"]";
    }
}
