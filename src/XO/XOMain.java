package XO;//Idan Abergel 208055665, Sveta Yashenko 323922328

import java.util.Scanner;

 public class XOMain {

     public static void main(String[] args){
         Scanner scanner = new Scanner(System.in);
         int choice = 0;
         while(choice == 0) {
             System.out.println("Choose game mode:");
             System.out.println("1 - User Vs. CPU");
             System.out.println("2 - CPU Vs. CPU");
             choice = scanner.nextInt();
             if(choice == 1 || choice == 2) break;
             else System.out.println("Invalid input, try again!");
         }

         Game game = new Game();
         Player p1, p2;
         if (choice == 1){
             //game = new UserGame();
             p1 = new UserPlayer(game, Player.PlayerType.X, scanner);
             p2 = new SelfPlayer(game, Player.PlayerType.O);
         }
         else {
             //game = new SelfGame();
             p1 = new SelfPlayer(game, Player.PlayerType.X);
             p2 = new SelfPlayer(game, Player.PlayerType.O);
         }
         p1.start();
         p2.start();

         try {
             p1.join();
             p2.join();
         } catch (InterruptedException e){
             Thread.currentThread().interrupt();
         }

         if (game.isGameOver()){
             char winner = game.getWinner();
             switch (winner){
                 case 'X':
                     System.out.println("Player X won!");
                     break;
                 case 'O':
                     System.out.println("Player O won!");
                     break;
                 default:
                     if(game.isBoardFull()) System.out.println("No winner this time");
                     if(game.isBoardFull()) System.out.println("The board is full!");
                     break;
             }
         }
     }
}