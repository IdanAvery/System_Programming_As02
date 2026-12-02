package XO;
//Idan Abergel 208055665, Sveta Yashenko 323922328

import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;

public class Game {
    private final int SIZE = 5;
    private final int WIN_LENGTH = 4;
    private final Cell[][] gameBoard;
    private boolean playerXTurn;
    private char winner;


    public Game(){
        gameBoard = new Cell[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++){
                gameBoard[i][j] = new Cell();
                gameBoard[i][j].setRow(i);
                gameBoard[i][j].setCol(j);
            }
        playerXTurn = true;
        winner = '\0';
    }
    public synchronized boolean getPlayerXTurn(){
        return playerXTurn;
    }

    public synchronized void printBoard(){
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++)
                System.out.print(gameBoard[i][j].getValue());
            System.out.println();
        }
        System.out.println();
    }
    public synchronized List<Cell> getFreeCells(){
        List<Cell> freeCells = new ArrayList<>();
        for(int i = 0; i < SIZE; i++)
            for(int j = 0; j < SIZE; j++)
                if(gameBoard[i][j].checkIfEmpty()) freeCells.add(new Cell(gameBoard[i][j]));
        return freeCells;
    }

    public synchronized void playMove(int row, int col, Player.PlayerType playerType){
        char symbol = (playerType == Player.PlayerType.X) ? 'X' : 'O';
        gameBoard[row][col].setValue(symbol);
        this.playerXTurn = ! this.playerXTurn;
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
    public synchronized boolean isCellEmpty(int row, int col){
        return gameBoard[row][col].checkIfEmpty();
    }

    private synchronized char checkLine(int startRow, int startCol, int dRow, int dCol){
        int endRow = startRow +(WIN_LENGTH -1) * dRow;
        int endCol = startCol +(WIN_LENGTH -1) * dCol;

        if (startRow < 0 || startRow >= SIZE || startCol < 0 || startCol >= SIZE) return '\0';
        if (endRow < 0 || endRow >= SIZE || endCol < 0 || endCol >= SIZE) return '\0';
        Cell first = gameBoard[startRow][startCol];
        if (first == null || first.checkIfEmpty() || first.getValue() == '-') return '\0';
        char playerChecked = first.getValue();

        for(int step = 1; step < WIN_LENGTH; step++){
            int r = startRow + step * dRow;
            int c = startCol + step * dCol;
            Cell next = gameBoard[r][c];
            if (next == null || next.checkIfEmpty() || next.getValue() != playerChecked) return '\0';
        }
        return playerChecked;
    }

    public synchronized char winningSymbol(){
        int i,j;
        char winner = '\0';
        //check lines
        for(i = 0; i < SIZE; i++){
            for(j = 0; j <= SIZE - WIN_LENGTH; j++){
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
        winner = winningSymbol();
        if (winner != '\0'){
            return true;
        }
        else return false;
    }

    public synchronized boolean isGameOver(){
        return hasWinner() || isBoardFull();
    }
    public synchronized char getWinner(){return winner;}

}
