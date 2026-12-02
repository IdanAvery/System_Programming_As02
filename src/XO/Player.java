package XO;
//Idan Abergel 208055665, Sveta Yashenko 323922328


public class Player {
    private boolean isXPlayer;

    public Player(char ch){
        switch (ch){
            case 'X':
                isXPlayer = true; break;
            case 'O':
                isXPlayer = false; break;
            default:
                System.out.println("Invalid input");
        }
    }

}

