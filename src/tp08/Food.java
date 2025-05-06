package tp08;

import java.time.LocalDate;

public class Food implements IProduct,Comparable<Food>{
    private String label;
    private double price;
    private LocalDate bestBeforeDate;
    private static int compt=0;

    Food(String label, double price, LocalDate bestBeforDate){
        if(label==null){
            this.label="refUnknown"+ compt;
            compt++;
        }else{this.label=label;}
        this.price=price;
        this.bestBeforeDate=bestBeforDate;
    }

    Food(String label,double price){
        this(label, price, LocalDate.now().plusDays(10));
    }

    public double getPrice(){
        return this.price;
    }
    public boolean isPerishable(){
        return true;
    }

    

    public String getLabel() {
        return label;
    }

    public LocalDate getBestBeforeDate() {
        return bestBeforeDate;
    }

    public static int getCompt() {
        return compt;
    }

    public String toString(){
        return "["+this.getLabel()+"="+this.getPrice()+" -> before "+this.bestBeforeDate.toString()+"]";
    }


    public boolean isBestBefore(LocalDate aDate){
        return this.bestBeforeDate.isBefore(aDate);
    }

    public int compareTo(Food other) {
        return this.bestBeforeDate.compareTo(other.bestBeforeDate);
    }
}
