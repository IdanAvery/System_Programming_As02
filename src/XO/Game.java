package XO;
//Idan Abergel 208055665, Sveta Yashenko 323922328

import java.util.ArrayList;
import java.util.List;

public class Game {
    private final int SIZE = 5;
    private final int WIN_LENGTH = 4;
    private Cell[][] gameBoard;
    private boolean playerXTurn;


    public Game(){
        gameBoard = new Cell[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++){
                gameBoard[i][j].setRow(i);
                gameBoard[i][j].setCol(j);
            }
        playerXTurn = true;
    }

    public synchronized void printBoard(){
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++)
                System.out.print(gameBoard[i][j]);
            System.out.println();
        }
    }
    public synchronized List<Cell> getFreeCells(){
        List<Cell> freeCells = new ArrayList<>();
        for(int i = 0; i < SIZE; i++)
            for(int j = 0; j < SIZE; j++)
                if(gameBoard[i][j].checkIfEmpty()) freeCells.add(new Cell(gameBoard[i][j]));
        return freeCells;
    }

    public synchronized void playX(int row, int col){
        gameBoard[row][col].setValue('X');
        playerXTurn = !playerXTurn;
    }
    public synchronized void playO(int row, int col){
        gameBoard[row][col].setValue('O');
        playerXTurn = !playerXTurn;
    }
    public synchronized boolean isBoardFull(){
        int i, j;
        //option 1 - check if the board is full
        for (i = 0; i < SIZE; i++)
            for(j = 0; j < SIZE; j++)
                if(gameBoard[i][j].checkIfEmpty()) return false;
                //if there's at least 1 more available cell, the game is not over
        return true;
    }

    private synchronized char checkLine(int startRow, int startCol, int dRow, int dCol){
        Cell first = gameBoard[startRow][startCol];
        Cell next;
        if(first.getValue() == '-') return '\0';

        char playerChecked = first.getValue();
        for(int step = 1; step < WIN_LENGTH; step++){
            next = gameBoard[startRow + step * dRow][startCol +step * dCol];
            if(next.checkIfEmpty() || next.getValue() != playerChecked) return '\0';
        }
        return playerChecked;
    }

    public synchronized char winningSymbol(){
        int i,j;
        char winner = '\0';
        //check lines
        for(i = 0; i < SIZE; i++){
            for(j = 0; j < SIZE; j++){
                winner = checkLine(i, j, 0, 1);
                if (winner != '\0') return winner;
            }
        }
        //check cols
        for(i = 0; i <= SIZE - WIN_LENGTH; i++){
            for (j = 0; j < SIZE; j++){
                winner = checkLine(i, j, 1, 0);
                if (winner != '\0') return winner;
            }
        }
        //diagonals (descending LTR)
        for(i = 0; i <= SIZE - WIN_LENGTH; i++){
            for(j = 0; j <= SIZE - WIN_LENGTH; j++){
                winner = checkLine(i, j, 1,1);
                if(winner != '\0') return winner;
            }
        }
        //diagonals (Ascending)
        for (i = 0; i <= SIZE - WIN_LENGTH; i++){
            for(j = WIN_LENGTH-1; j < SIZE; j++){
                winner = checkLine(i, j, 1, -1);
                if(winner != '\0') return winner;
            }
        }
        return '\0';//no winner
    }

    public synchronized boolean hasWinner(){
        return winningSymbol() != '\0';
    }

}
