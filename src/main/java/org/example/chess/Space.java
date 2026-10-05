package org.example.chess;

import javafx.geometry.HPos;

public class Space {


    final boolean black;
    Piece piece=null;
    final int Vpos;
    final Horizontalcoordinate Hpos;

    public Space(int vpos, int hpos) {
        this.black = (vpos+hpos)%2==0;
        Vpos = vpos;
        Hpos = Horizontalcoordinate.values()[hpos%8];
    }

    public String info() {
        return "this is "+Hpos+ (Vpos+1)+", and this is a "+ (black?"black":"white")+" square";
    }

    @Override
    public String toString() {

        if (piece == null) return black? "[#]" : "[ ]";
        else return "["+piece.toString()+"]";
    }

    public Piece getPiece() {
        return this.piece;
    }

    public Piece removePiece() {
        Piece p = this.piece;
        this.piece=null;
        return p;
    }

    public boolean put(Piece piece) {
        if(this.piece== null) {
            this.piece = piece;
            return true;
        }
        else if (this.piece.black== piece.black) return false;
        else {
            this.piece = piece;
            return true;
        }
    }
}
