package org.example.chess;
import javafx.util.Pair;

import static org.example.chess.PieceName.*;

public class Player {

    public final boolean black;
    Piece[] ownedPieces;

    Board board;

    public Player(boolean black, Board board){
        this.black=black;
        this.board=board;
        getAndPlacePieces();
    }

    //il giocatore ha i pezzi e sa come è messo il campo.
    public void getAndPlacePieces(){
        Pair <Piece[], Piece[]> pieces = Piece.getPieceList(this.black, board.chessboard[0].length);

        Piece[] pawns = pieces.getKey();
        Piece[] theOtherOnes = pieces.getValue();

        for (int i =0; i < pawns.length; i++){
            pawns[i].putIn(board,black?board.chessboard.length-2:1,i);
        }
        for (int i =0; i < theOtherOnes.length; i++){
            theOtherOnes[i].putIn(board,black?board.chessboard.length-1:0,i);
        }
    }

    public void movePiece(Horizontalcoordinate initX, int initY,Horizontalcoordinate finalX, int finalY){}
}
