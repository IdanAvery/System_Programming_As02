package XO;
//Idan Abergel 208055665, Sveta Yashenko 323922328


public abstract class Player extends Thread {
    public enum PlayerType {
        X, O
    }
    protected final PlayerType playerType;
    protected final Game game;

    public Player (Game g, PlayerType pt){
        this.game = g;
        this.playerType = pt;
    }
    protected boolean isMyTurn(){
        boolean xTurn = game.getPlayerXTurn();
        return ((playerType == PlayerType.X && xTurn) || (playerType == PlayerType.O && !xTurn));
    }


}

