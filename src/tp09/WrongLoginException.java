package tp09;

public class WrongLoginException extends Exception{
    WrongLoginException(){super("Username is Wrong");}
    WrongLoginException(String name){super(name);}
}
