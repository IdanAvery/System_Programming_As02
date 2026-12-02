package XO;
//Idan Abergel 208055665, Sveta Yashenko 323922328

import java.util.Arrays;

public class Game {
    private final int SIZE = 5;
    private Cell[][] gameBoard;
    private boolean playerXTurn;
    private boolean GameOver;

    public Game(){
        gameBoard = new Cell[SIZE][SIZE];
        GameOver = false;
        playerXTurn = true;
    }

    public void printBoard(){
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++)
                System.out.print(gameBoard[i][j]);
            System.out.println();
        }
    }
   // public Cell getFreeCells(){}

    public void playX(int row, int col){
        gameBoard[row][col].setValue('X');
        playerXTurn = !playerXTurn;
    }
    public void playO(int row, int col){
        gameBoard[row][col].setValue('O');
        playerXTurn = !playerXTurn;
    }

}
