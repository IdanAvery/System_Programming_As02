package Stocks;

import java.security.InvalidParameterException;

public class StockServer {
	
	private int microsoftValue = 220;
	private int appleValue = 110;
	private int googleValue = 1512;
	
	public enum Stock {
	    MICROSOFT {
	        @Override
	        public String toString() { return "Microsoft"; }
	    },
	    APPLE {
	        @Override
	        public String toString() { return "Apple"; }
	    },
	    GOOGLE {
	        @Override
	        public String toString() { return "Google"; }
	    }
	}	
	
	public synchronized int GetStock(Stock stock) {
		switch(stock) {
		case MICROSOFT:
			return microsoftValue;
		case APPLE:
			return appleValue;
		case GOOGLE:
			return googleValue;
		default:
			throw new InvalidParameterException("no such stock type");
		}
	}
	
	//answer to 1-2 -> users only view the stock data (read-only), 
	//and no update/change the data while the program runs. 
	//When a class is immutable, its data cannot be changed after creation.This makes it automatically thread-safe.

    //Option B (synchronization and mutual exclusion) is not a good fit here because locks are meant to prevent conflicts when threads 
	//write or modify data. If we use synchronization when threads only read, they will have to wait in line for each other (blocking).
	//This hurts performance and ruins concurrency for no reason, since nobody is changing the data anyway.
	
	//answer to 3 
	public synchronized void UpdateStock(Stock stock, int value) {
		if (stock == null) {
	        throw new InvalidParameterException("no such stock type");
	    }
	    switch (stock) {
	    
	        case MICROSOFT:
	            this.microsoftValue = value;
	            break;
	        case APPLE:
	            this.appleValue = value;
	            break;
	        case GOOGLE:
	            this.googleValue = value;
	            break;
	        default:
	            throw new InvalidParameterException("no such stock type");
	    }
	}
	//answer to 1-4 ->Option B (synchronization and mutual exclusion) is a good fit here because locks are meant to prevent conflicts when threads 
	//write or modify data,and after this modification its what happening 
		
	    
}

