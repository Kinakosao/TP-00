package tpQU.tp05;

public class Fraction extends Number{
    private int num;
    private int denom;

    Fraction(int num, int denom){
        this.num=num;
        this.denom=denom;
    }
    public String toString(){
        return "num = "+ this.num +" denom = " +this.denom;
    }
    public double doubleValue(){
        return num/denom;
    }
    public float floatValue(){
        return num/denom;
    }
    public int intValue(){
        return num/denom;
    }
    public long longValue(){
        return num/denom;
    }
}