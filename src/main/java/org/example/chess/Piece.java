package org.example.chess;

import javafx.util.Pair;

public class Piece {

    private char piece;
    // p (pawn), b (bishop), k (knight), r (rook), Q (queen), K (king)
    final boolean black;

    private Piece(boolean black, char piece) {
        this.black = black;
    }

    public Piece setPawn (boolean black){
        return new Piece(black, 'p');
    }

    public Piece setBishop (boolean black){
        return new Piece(black, 'b');
    }

    public Piece setKnight (boolean black){
        return new Piece(black, 'k');
    }

    public Piece setRook (boolean black){
        return new Piece(black, 'r');
    }

    public Piece setQueen (boolean black){
        return new Piece(black, 'Q');
    }

    public Piece setKing (boolean black){
        return new Piece(black, 'K');
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
