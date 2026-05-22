package org.example.chess;

import javafx.geometry.HPos;

public class Space {


    final boolean black;
    Piece piece;
    final int Vpos;
    final Horizontalcoordinate Hpos;

    public Space(int vpos, int hpos) {
        assert  vpos < 9;
        assert  vpos > 0;

        assert hpos < 9;
        assert hpos > 0;


        this.black = (vpos+hpos)%2==0;
        Vpos = vpos;
        Hpos = Horizontalcoordinate.values()[hpos];
    }

    public String color() {
        if (piece == null) return black? "[#]" : "[ ]";
        else return "["+piece.toString()+"]";
    }

    public String pedantic(){
        return " "+Hpos+ (Vpos+1)+" ";
    }

    @Override
    public String toString() {
        return "this is "+Hpos+ (Vpos+1)+", and this is a "+ (black?"black":"white")+" square";
    }
}
