package tpQU.tp04;

public enum Container {BLISTER(1),BOX(10),CRATE(50);
    private int capacity;
    Container(int i) {
        this.capacity=i;
    }

    public int getCapacity(){
        return this.capacity;
    } 
}
