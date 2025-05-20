package tp09;

import java.util.Scanner;

public class LogInManagement {
    public static final String LOGIN = "Yellow";
    public final static String PWD="azerty";

    public void getUserPwd() throws WrongPwdException, WrongLoginException, WrongInputLengthException{
        Scanner scanner=new Scanner(System.in);
        String input1= scanner.nextLine();
        if(input1.length()>=10){
            throw new WrongInputLengthException();
        }
        if(!input1.equals(LogInManagement.LOGIN)){
            throw new WrongLoginException();
        }else{
            System.out.println("Right Username");
        }
        String input2= scanner.nextLine();
        if(input2.length()>=10){
            throw new WrongInputLengthException();
        }
        if(!input2.equals(LogInManagement.PWD)){
            throw new WrongPwdException();
        }else{
            System.out.println("Right Password");
        }
    }
}

    
