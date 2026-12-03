package XO;
//Idan Abergel 208055665, Sveta Yashenko 323922328
import java.util.List;
import java.util.Random;

public class SelfPlayer extends Player{
        private final Random rand = new Random();
        public SelfPlayer(Game g, PlayerType pt){
                super(g, pt);
        }

        @Override
        public void run(){
                while(!game.isGameOver()){
                        try{
                                Thread.sleep(500);
                        }catch (InterruptedException e){
                                Thread.currentThread().interrupt();
                                break;
                        }
                        synchronized (game){
                                if(game.hasWinner()) break;
                                if(game.isBoardFull()) break;
                                if(isMyTurn()){
                                        List<Cell> freeCells = game.getFreeCells();
                                        if(freeCells.isEmpty()){
                                                System.out.println("Board is full!");
                                                break;
                                        }
                                        Cell chosen = freeCells.get(rand.nextInt(freeCells.size()));
                                        game.playMove(chosen.getRow(), chosen.getCol(), playerType);
                                        game.printBoard();
                                        game.notifyAll();
                                }

                        }
                }
        }
}
