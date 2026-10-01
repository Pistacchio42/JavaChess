package org.example.chess;

import javafx.util.Pair;
import org.example.chess.pieces.*;

import java.util.ArrayList;

import static org.example.chess.PieceName.*;

public class Piece {

    public Integer x;
    public Integer y;
    public final boolean black;

    boolean eaten =false;

    public Piece (boolean black){
        this.black = black;
    }

    public boolean putIn(Board board, int x, int y){
        if(x <= board.chessboard.length && y <= board.chessboard[0].length)
            board.chessboard[x][y].piece=this;
        return false;
    }

    public static Pair<Piece[],Piece[]> getPieceList(boolean black, int chessboardLength){
        ArrayList<Piece> pawns = new ArrayList<>();
        for (int i =0; i<chessboardLength; i++) pawns.add( new Pawn(black));
        Piece[] pawnsRow = pawns.toArray(new Piece[0]);
        Piece[] theOtherStuff = theOtherStuff(chessboardLength, black);
        return new Pair<>(pawnsRow,theOtherStuff);
    }

    private static Piece[] theOtherStuff(int chessboardLength, boolean black) {
        //rkb rk KQ kr bkr
        ArrayList <Piece> otherStuff = new ArrayList<>();
        int iter = (chessboardLength/2) -1;
        ArrayList <Piece> repetition = new ArrayList<>();

        if (chessboardLength > 2) {
            for (int i =0 ; i < iter; i++){
                switch (i%3){
                    case 0: repetition.add( new Rook(black));
                        break;
                    case 1: repetition.add( new Knight(black));
                        break;
                    case 2: repetition.add( new Bishop(black));
                        break;
                    default: throw new RuntimeException();
                }
            }
            for (Piece p : repetition) otherStuff.add(p);
        }
        otherStuff.add(new King(black));
        otherStuff.add(new Queen(black));

        if (chessboardLength > 2) {
            for (Piece p : repetition.reversed()) otherStuff.add(p);
        }

        return otherStuff.toArray(new Piece[0]);
    }

    public boolean legalPosition(int modX, int modYN){
        return false;
    }

    @Override
    public String toString() {
        return "?";
    }
}
