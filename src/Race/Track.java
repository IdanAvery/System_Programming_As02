package Race;
//Idan Abergel 208055665, Svets Yashenko 323922328

public class Track {
    private int finishedRacers = 0;

    public void finished(){
        finishedRacers++;
        switch (finishedRacers){
            case 1:
                System.out.println("Racer " + "finished 1st");
                break;
            case 2:
                System.out.println("Racer " + "finished 2nd");
                break;
            case 3:
                System.out.println("Racer " + "finished 3rd");
                break;
            default:
                System.out.println("Racer " + "finished " + finishedRacers +"th");
        }
    }
}
