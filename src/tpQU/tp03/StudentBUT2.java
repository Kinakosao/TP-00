public class StudentBUT2 extends Student{
    private final static int DEFAULT_DURATION_STUDENT2=30;

    StudentBUT2(String name, String forename){
        super(name,forename);
    }
    StudentBUT2(String name, String forename,boolean thirdTimeCredit){
        super(name,forename,thirdTimeCredit);
    }

    @Override
    public int getDefaultDuration(){
        return Student1.DEFAULT_DURATION_STUDENT1;
    }
    @Override
    public int getDuration(){
        int result= getDefaultDuration();
        if(!this.thirdTimeCredit) return result;
        result=(int) (result*(1+1/3));
        return result;
    }
}
