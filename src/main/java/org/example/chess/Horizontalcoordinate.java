package org.example.chess;

import javafx.util.Pair;

public enum Horizontalcoordinate {
    A, B, C, D, E, F, G, H;

    public static Pair<Integer, Integer> coordinate(Horizontalcoordinate letter, int number){
        return new Pair(letter.ordinal(),number-1);
    }
}
