package org.example.chess;

import javafx.util.Pair;

import java.sql.SQLOutput;
import java.util.ArrayList;

import static org.example.chess.Horizontalcoordinate.*;

public class Board {
    final Space [][] chessboard;

    public Space s(Horizontalcoordinate lettera, int numero){
        Pair g = coordinate(lettera, numero);
        return chessboard[(int) g.getKey()][(int)g.getValue()];
    }

    public Board() {
        ArrayList<ArrayList<Space>> construction = new ArrayList<>(new ArrayList<>());
        for (int vert = 0; vert < 8; vert++){
            construction.add(new ArrayList<>());
            for (int hrz = 0; hrz < 8 ; hrz ++){
                Space temp = new Space(vert, hrz);
                construction.get(vert).add(temp);
            }
        }
        chessboard= construction.stream().map(u -> u.toArray(new Space[0])).toArray(Space[][]::new);
    }

    public void printBoard(){
        System.out.println("    A  B  C  D  E  F  G  H");
        for (int x = 7; x>=0; x--) {
            System.out.print((x+1)+ "  ");
            for (int y = 0; y < chessboard[x].length; y++) {
                System.out.print(chessboard[x][y].color());
            }
            System.out.println();
        }
    }



    public static void main(String[] args) {
        Board b = new Board();
        b.printBoard();
    }
}
