package tpQU.tp03;

public class Student1 extends Student {
    private final static int DEFAULT_DURATION_STUDENT1= 20;

    Student1(String name, String forename){
        super(name, forename);
    }
    Student1(String name, String forename, boolean thirdTimeCredit){
        super(name, forename,thirdTimeCredit);
    }
    @Override
    public int getDefaultDuration(){
        return this.DEFAULT_DURATION_STUDENT1;
    }
    public int getDuration() {
        if(this.thirdTimeCredit)return this.DEFAULT_DURATION_STUDENT1*(1+(1/3));
        else return this.DEFAULT_DURATION_STUDENT1;
    }

    @Override
    public String toString(){
        return super.toString() +" ("+ this.getDuration()+") ";
    }
}
