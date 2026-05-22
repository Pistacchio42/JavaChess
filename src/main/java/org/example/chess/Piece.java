package org.example.chess;

import javafx.util.Pair;

public class Piece {

    PieceName piece;
    Integer x;
    Integer y;

    public Piece (PieceName piece){
        this.piece = piece;
    }

    public boolean putIn(Board board, int x, int y){
        if(x <= board.chessboard[0].length && y <= board.chessboard.length)
            board.chessboard[x][y].piece=this;
        return false;

    }

    @Override
    public String toString() {
        return super.toString();
    }
}
