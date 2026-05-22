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

    public Board(int height, int width) {
        ArrayList<ArrayList<Space>> construction = new ArrayList<>(new ArrayList<>());
        for (int vert = 0; vert < height; vert++){
            construction.add(new ArrayList<>());
            for (int hrz = 0; hrz < width ; hrz ++){
                Space temp = new Space(vert, hrz);
                construction.get(vert).add(temp);
            }
        }
        chessboard= construction.stream().map(u -> u.toArray(new Space[0])).toArray(Space[][]::new);
    }

    public void printBoard(){int charvalue= "A".charAt(0);
        String next = String.valueOf( (char) (charvalue + 1));
        System.out.print("    ");
        for (int x = 0; x<chessboard[0].length; x++){
            System.out.print((char) (charvalue + x)+ "  ");
        }
        System.out.println();
        for (int x = chessboard.length-1; x>=0; x--) {
            System.out.print((x+1)+ "  ");
            for (int y = 0; y < chessboard[x].length; y++) {
                System.out.print(chessboard[x][y]);
            }
            System.out.println();
        }
    }



    public static void main(String[] args) {
        Board b = new Board(8,8);
        b.printBoard();
    }
}
