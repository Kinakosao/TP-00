package tp08;

public class Furniture implements IProduct{
    private String label;
    private double price;
    private static int comp=0;


    public Furniture(String label, double price) {
        if(label==null){
            this.label="refUnknown"+comp;
            comp++;
        }
        this.label = label;
        this.price = price;
    }


    public String getLabel() {
        return label;
    }


    public double getPrice() {
        return price;
    }


    public static int getComp() {
        return comp;
    }

    public String toString(){
        return "["+this.getLabel()+"="+this.getPrice()+"]";

    }

    public boolean isPerishable(){
        return false;
    }
}
