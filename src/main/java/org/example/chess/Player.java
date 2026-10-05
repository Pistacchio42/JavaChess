package org.example.chess;
import javafx.util.Pair;
import org.example.chess.pieces.Rook;

public class Player {

    public final boolean black;
    Piece[] ownedPieces;

    Board board;

    public Player(boolean black, Board board){
        this.black=black;
        this.board=board;
        getAndPlacePieces();
    }

    public Player(boolean black, Board board,boolean test){
        this.black=black;
        this.board=board;
        if (!test) getAndPlacePieces();
        else getAndPlaceTest();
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

    public void getAndPlaceTest(){
        new Rook (this.black).putIn(board, 1, 1);

    }

    public boolean movePiece(Horizontalcoordinate initX, int initY,Horizontalcoordinate finalX, int finalY){
        if (board.occupiedPath(initX, initY, finalX, finalY)) return false;
        Piece piece = board.get(initX,initY);
        if(piece== null) return false;
        return board.put(piece,finalX,finalY);

    }
}
