package XO;
//Idan Abergel 208055665, Sveta Yashenko 323922328
import javax.swing.*;
import java.util.Scanner;

public class UserPlayer extends Player {
    private Scanner scan = new Scanner(System.in);
    public UserPlayer(Game g, PlayerType pt, Scanner scan){
        super(g, pt);
        this.scan = scan;
    }
    @Override
    public void run(){
        while(true){
            synchronized (game){
                if (game.hasWinner()) break;
                if (game.isBoardFull()) break;
                if (!isMyTurn()){
                    try {
                        game.wait(200);
                    }catch (InterruptedException e){
                        return;
                    }
                    continue;
                }
            }
            System.out.println("Player "+ this.playerType + ", enter row (0-4)");
            int row = scan.nextInt();
            System.out.println("Player "+ this.playerType + ", enter column (0-4)");
            int col = scan.nextInt();
            synchronized (game){
                if (game.hasWinner())break;
                if (game.isBoardFull()) break;
                if (!isMyTurn()) continue;
                if(game.isCellEmpty(row, col)){
                    game.playMove(row, col, this.playerType);
                    game.printBoard();
                    game.notifyAll();
                }else System.out.println("Cell is not empty, try again/");
            }
        }
    }
}
