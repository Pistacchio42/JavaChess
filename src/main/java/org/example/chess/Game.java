package org.example.chess;

public class Game {

    //istanzia i due giocatori, e il tavolo da gioco.

    //dei giocatori chiede il nome, prima al bianco poi al nero.
    public static void main(String[] args) {
        Board b = new Board(6,6);
        Player G1 = new Player(false, b);
        Player G2 = new Player(true, b);
        b.printBoard();
    }
}
