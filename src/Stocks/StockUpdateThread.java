package Stocks;
//Idan Abergel 208055665, Sveta Yashenko 323922328

import java.util.Random;


public class StockUpdateThread extends Thread{
	private final StockServer stockServer;
    private final Random random = new Random();

    public StockUpdateThread(StockServer stockServer) {
        this.stockServer = stockServer;
    }
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
        	for (StockServer.Stock s : StockServer.Stock.values()) {
        	    int randomValue = random.nextInt(401) + 100;
        	    stockServer.UpdateStock(s, randomValue);
        	}
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}


