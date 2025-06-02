package tpQU.tp05;

public class NumberFactory {

    public static Number number(int value) {
        return Integer.valueOf(value);
    }

    public static Number number(long value) {
        return Long.valueOf(value);
    }

    public static Number number(float value) {
        return Float.valueOf(value);
    }

    public static Number number(double value) {
        return Double.valueOf(value);
    }

    public static Number number(String value)throws NumberFormatException{
        try{
            return Double.parseDouble(value);
       }catch(NumberFormatException e){
        System.out.println(e);
        return null;
       }
    }

    public static Number number(int num, int denom) {
        if(denom == 0){
            throw new ArithmeticException("Division par 0 interdit brother !");
        }
        return new Fraction(num,denom);
    }
}

