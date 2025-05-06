package tp08;

import java.util.ArrayList;

public class Shelf {
    private boolean refrigerated;
    int capacitymax;
    private ArrayList<IProduct> shelves;

    Shelf(boolean refrigerated,int capacitymax, ArrayList<IProduct> shelves){
        this.refrigerated=refrigerated;
        this.capacitymax=capacitymax;
        this.shelves=shelves;
    }
    Shelf(boolean refrigerated,int capacitymax){
        this(refrigerated, capacitymax, new ArrayList<IProduct>());
    }


    public ArrayList<IProduct> getShelves(){
        return this.shelves;
    }

    public boolean isFull(){
        return this.shelves.size() >= capacitymax ;
    }
    public boolean isEmpty(){
        return this.shelves.isEmpty();
    }

    public boolean isRefrigerated(){
        return this.refrigerated;
    }


    public String toString(){
        return "["+isRefrigerated()+" : "+this.capacitymax+" -> ["+this.shelves.toString()+"] ]";
    }

    boolean add(IProduct p){
        if(p.isPerishable()==this.refrigerated && !isFull()){
            this.shelves.add(p);
            return true;
        }else{
            return false;
        }
    }
}
