public class StudentBUT1 extends Student {
    private final static int DEFAULT_DURATION_STUDENT1 = 20 ;


    StudentBUT1(String name, String forename){
        super(name,forename);
        this.thirdTimeCredit =false;
    }
    StudentBUT1(String name, String forename, boolean thirdTimeCredit){
        super(name,forename);
        this.thirdTimeCredit = thirdTimeCredit;
    }


    public int getDefaultDuration(){
        return Student1.DEFAULT_DURATION_STUDENT1;
    }

    public int getDuration(){
        int result= getDefaultDuration();
        if(!this.thirdTimeCredit) return result;
        result=(int) (result*(1+1/3));
        return result;
    }

}
