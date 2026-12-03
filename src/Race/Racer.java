package Race;
//Idan Abergel 208055665, Sveta Yashenko 323922328

import java.util.Random;

public class Racer implements Runnable {
    private static int globalID = 1;
    private int id;
    private int speed;
    private Track track;

    public Racer(int s, Track t){
    	     this.speed= s;
    	     this.track=t;
    	     this.id = globalID ++;
    	    

    }
    
    public void go() {
    	
    Thread.currentThread().setPriority(this.speed);
    
    for(int i =1;i<=100;i++) {
   
    	System.out.println("Runner "+this.id + " ran "+i + " meters");
  	
    	}
    track.finished(id);

    }

    @Override
    public void run() {
      go();
    }
}
