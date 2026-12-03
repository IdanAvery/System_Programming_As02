package XO;
//Idan Abergel 208055665, Sveta Yashenko 323922328

public class Cell {
    private int row;
    private int col;
    private char value;
    private boolean isEmpty;

    public Cell(){
        value = '-';
        isEmpty = true;
    }
    public Cell(Cell c){
        this.row = c.getRow();
        this.col = c.getCol();
        this.value = c.getValue();
        this.isEmpty = c.checkIfEmpty();
    }

    public int getRow(){return row;}
    public int getCol(){return col;}
    public boolean checkIfEmpty(){return isEmpty;}
    public char getValue(){return value;}

    public void setValue(char val){
        value = val;
        isEmpty = false;
    }
    public void setRow(int r){row = r;}
    public void setCol(int c){col = c;}
}
