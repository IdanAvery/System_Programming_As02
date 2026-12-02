package XO;
//Idan Abergel 208055665, Sveta Yashenko 323922328

public class Game {
    private final int SIZE = 5;
    private Cell[][] gameBoard;
    private boolean playerXTurn;


    public Game(){
        gameBoard = new Cell[SIZE][SIZE];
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
    public boolean isGameOver(){
        //option 1 - check if the board is full
        for (int i = 0; i < SIZE; i++)
            for(int j = 0; j < SIZE; j++)
                if(gameBoard[i][j].checkIfEmpty()) return false;
                //if there's at least 1 more available cell, the game is not over
        return true;
    }

}
