package XO;
//Idan Abergel 208055665, Svets Yashenko 323922328

import java.util.Arrays;

public class Game {
    private final int SIZE = 5;
    private Cell[][] gameBoard;

    public Game(){
        gameBoard = new Cell[SIZE][SIZE];
    }

    public void printBoard(){
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++)
                System.out.print(gameBoard[i][j]);
            System.out.println();
        }
    }
    public Cell getFreeCells(){

    }

}
