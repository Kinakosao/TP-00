package tp09;

public class WrongPwdException extends Exception {
    WrongPwdException(){super("Passeword is Wrong");}
    WrongPwdException(String name){super(name);}
}
