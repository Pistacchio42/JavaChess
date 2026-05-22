package org.example.chess;

import javafx.util.Pair;

import java.sql.SQLOutput;
import java.util.ArrayList;

public class Board {
    final Space [][] chessboard;

    public Board() {
        boolean black = true;
        ArrayList<ArrayList<Space>> construction = new ArrayList<>(new ArrayList<>());
        for (int vert = 8; vert> 0; vert--){
            black = !black;
            construction.add(new ArrayList<>());
            for (int hrz = 8; hrz > 0 ; hrz --){
                Space temp = new Space(black, vert, hrz);
                construction.get(8-vert).add(temp);
                black = !black;
            }
        }
        chessboard= construction.stream().map(u -> u.toArray(new Space[0])).toArray(Space[][]::new);
    }

    public void printBoard(){
        System.out.println("    A  B  C  D  E  F  G  H");
        for (int x = 0; x<chessboard.length; x++) {
            System.out.print(8-x+ "  ");
            for (int y = 0; y < chessboard[x].length; y++) {
                System.out.print(chessboard[x][y]);
            }
            System.out.println();
        }
    }

    public Pair<Integer, Integer> info(char letter, int number){
        return null;
    }

    public static void main(String[] args) {
        Board b = new Board();
        b.printBoard();
    }
}
