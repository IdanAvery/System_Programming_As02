package XO;
//Idan Abergel 208055665, Sveta Yashenko 323922328

public class Cell {
    private int row;
    private int col;
    private char value;

    public Cell(){
        value = '-';
    }

    public int getRow(){return row;}
    public int getCol(){return col;}
    public void setValue(char val){value = val;}
}
