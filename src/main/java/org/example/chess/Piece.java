package org.example.chess;

import javafx.util.Pair;

import static org.example.chess.PieceName.*;
import static org.example.chess.PieceName.b;

public class Piece {

    PieceName piece;
    Integer x;
    Integer y;
    final boolean black;

    PieceName promotion=null;
    boolean eaten =false;

    public Piece (PieceName piece, boolean black){
        this.piece = piece;
        this.black = black;
    }

    public boolean putIn(Board board, int x, int y){
        if(x <= board.chessboard[0].length && y <= board.chessboard.length)
            board.chessboard[x][y].piece=this;
        return false;

    }

    public static Pair<Piece[],Piece[]> getPieceList(boolean black){
        Piece[] pawnsRow = new Piece[]{new Piece(p, black), new Piece(p, black), new Piece(p, black), new Piece(p, black), new Piece(p, black), new Piece(p, black), new Piece(p, black), new Piece(p, black)};
        Piece[] theOtherStuff = new Piece[]{new Piece(r, black), new Piece(k, black), new Piece(b, black), new Piece(K, black), new Piece(Q, black), new Piece(b, black), new Piece(k, black), new Piece(r, black)};
        return new Pair<>(pawnsRow,theOtherStuff);
    }

    @Override
    public String toString() {
        switch (piece){
            case p: return black?"\u001B[35mp\u001B[0m":"\u001B[33mp\u001B[0m";
            case r: return black?"\u001B[35mr\u001B[0m":"\u001B[33mr\u001B[0m";
            case k: return black?"\u001B[35mk\u001B[0m":"\u001B[33mk\u001B[0m";
            case b: return black?"\u001B[35mb\u001B[0m":"\u001B[33mb\u001B[0m";
            case Q: return black?"\u001B[35mQ\u001B[0m":"\u001B[33mQ\u001B[0m";
            case K: return black?"\u001B[35mK\u001B[0m":"\u001B[33mK\u001B[0m";
        }
        return " ";
    }

    public String toString(boolean pedantic){
        String me="";
        switch (piece){
            case p: me = "pawn"; break;
            case r: me = "rook"; break;
            case k: me = "knight"; break;
            case b: me = "bishop"; break;
            case Q: me = "Queen"; break;
            case K: me = "King"; break;
            default: me = "error";
        }
        return "this is a "+(black?"black ":"white ")+me;
    }
}
