package Stocks;
//Idan Abergel 208055665, Svets Yashenko 323922328

import java.util.Random;

public class StocksMain {
    public static void main(String[] args) {
        StockServer server = new StockServer();

        StockUpdateThread Manager = new StockUpdateThread(server);

        Thread Tami = new Thread(new Runnable() {
            @Override
            public void run() {
                readStock(server, "Tami Tan", StockServer.Stock.MICROSOFT);
            }
        });

        Thread Tim = new Thread(new Runnable() {
            @Override
            public void run() {
                readStock(server, "Tim Saroli", StockServer.Stock.APPLE);
            }
        });

        Thread Sima = new Thread(new Runnable() {
            @Override
            public void run() {
                readStock(server, "Sima Didas", StockServer.Stock.GOOGLE);
            }
        });

       
        Manager.start();
        Tami.start();
        Tim.start();
        Sima.start();
    }

   
    private static void readStock(StockServer server, String name, StockServer.Stock stock) {
        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            int value = server.GetStock(stock);
        
            System.out.println("Name: " + name + ", " + stock + " Stock: " + value + " USD");

            try {
                Thread.sleep(random.nextInt(2001) + 1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}