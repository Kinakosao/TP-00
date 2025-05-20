package tp09;

public class WrongInputLengthException extends Exception{
    WrongInputLengthException(){super("input lenght is long");}
    WrongInputLengthException(String name){super(name);}
}
