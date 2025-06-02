package tpQU.tp05;

public class Piece extends Element{
    private int inventoryNumber;

    public Piece(String name,int inventoryNumber) {
        super(name);
        this.inventoryNumber=inventoryNumber;
    }


    public String getName() {
        return name;
    }

    public int getInventoryNumber() {
        return inventoryNumber;
    }

    @Override
    public String toString() {
        return name + "(N." + inventoryNumber + ")";
    }
}
