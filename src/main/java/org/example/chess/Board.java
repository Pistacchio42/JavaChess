package org.example.chess;

import javafx.util.Pair;
import java.util.ArrayList;

import static org.example.chess.Horizontalcoordinate.*;

public class Board {
    final Space [][] chessboard;

    public Space at(Horizontalcoordinate lettera, int numero){
        Pair g = coordinate(lettera, numero);
        return chessboard[(int) g.getValue()][(int)g.getKey()];
    }

    public Piece get(Horizontalcoordinate lettera, int numero){
        Pair g = coordinate(lettera, numero);
        return chessboard[(int) g.getValue()][(int)g.getKey()].removePiece();
    }

    public Board(int height, int width) {
        assert height > 1;
        assert width > 1;
        if (height%2 != 0) height++;
        if (width%2 != 0) width++;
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

    public Board(int height, int width, boolean test) {
        assert height > 1;
        assert width > 1;
        if (height%2 != 0) height++;
        if (width%2 != 0) width++;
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

    public void printBoard(){
        System.out.print("    ");
        for (int x = 0; x<chessboard[0].length; x++){
            System.out.print((char) ((x% 26)+65)+ "  ");
        }
        System.out.println();
        for (int x = chessboard.length-1; x>=0; x--) {
            if (chessboard.length>9 && (x+1) < 10) System.out.print(0);
            System.out.print((x+1)+ "  ");
            for (int y = 0; y < chessboard[x].length; y++) {
                System.out.print(chessboard[x][y]);
            }
            System.out.println();
        }
    }

    @Override
    public String toString(){
        String ret="    ";
        for (int x = 0; x<chessboard[0].length; x++){
            ret +=(char) ((x% 26)+65)+ "  ";
        }
        ret+="\n";
        for (int x = chessboard.length-1; x>=0; x--) {
            if (chessboard.length>9 && (x+1) < 10) ret+="0";
            ret += (x+1)+ "  ";
            for (int y = 0; y < chessboard[x].length; y++) {
                ret += chessboard[x][y];
            }
            ret += "\n";
        }
        return ret;
    }

    /*
        metodo che controlla se la linea di movimento è occupata
        deve tenere conto se la posizione finale è occupata da un altra pedina che può mangiare
    */
    public boolean occupiedPath(Horizontalcoordinate startX, int startY, Horizontalcoordinate endx, int endY){
        //ci sono tre tipi di percorso da controllare: diagonale, retta e cavallo


        return true;
    }

    public boolean put(Piece piece, Horizontalcoordinate finalX, int finalY) {
        return at(finalX,finalY).put(piece);
    }
}
