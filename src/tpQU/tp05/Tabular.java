package tpQU.tp05;

import java.util.ArrayList;

public class Tabular{
    private ArrayList<Number >tab;

    Tabular(int size){
        this.tab = new ArrayList<Number>(size);
    }

    public void set(int idx , Number value){
        this.tab.add(idx, value);
    }
    public Number max() {
        Number max = tab.get(0);
        for (Number n : tab) {
            if (n != null && (max == null || n.doubleValue() > max.doubleValue())) {
                max = n;
            }
        }
        return max;
    }


    public String toString(){
        return this.tab.toString();
    }
}