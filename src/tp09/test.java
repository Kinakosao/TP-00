package tp09;
import tp09.LogInManagement;
public class test {
    public static void main(String[] args){
        LogInManagement dd = new LogInManagement();
        boolean tmp = true;
        while(tmp){
            try{
                dd.getUserPwd();
                tmp=false;
            }catch(WrongInputLengthException a){
                System.out.println(a);
            }catch(WrongLoginException e){
                System.out.println(e);
            }catch(WrongPwdException c){
                System.out.println(c);
            }
        }
    }
}
