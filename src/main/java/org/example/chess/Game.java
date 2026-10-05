package org.example.chess;

import static org.example.chess.Horizontalcoordinate.*;

public class Game {

    //istanzia i due giocatori, e il tavolo da gioco.

    //dei giocatori chiede il nome, prima al bianco poi al nero.
    public static void main(String[] args) {
        Board b = new Board(6,6,true);
        // TODO implementa il movimento dei pezzi
        Player G1 = new Player(false, b,true);
        //Player G2 = new Player(true, b);
        b.printBoard();
        G1.movePiece(B,2, F,2);
        b.printBoard();
    }
}
