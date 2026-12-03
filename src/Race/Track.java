package Race;
//Idan Abergel 208055665, Sveta Yashenko 323922328

public class Track {
    private int finishedRacers = 0;

    public void finished(int id){
        finishedRacers++;
        switch (finishedRacers){
            case 1:
                System.out.println("Racer " + id + " finished 1st");
                break;
            case 2:
                System.out.println("Racer "+ id + " finished 2nd");
                break;
            case 3:
                System.out.println("Racer "+ id + " finished 3rd");
                break;
            default:
                System.out.println("Racer " + id + " finished " + finishedRacers +"th");
        }
    }
}
