package tpQU.tp03;

public class StudentBUT1 extends Person {
    private final static int DEFAULT_DURATION_STUDENT1= 20;
    private boolean thirdTimeCredit;

    StudentBUT1(String name, String forename){
        super(name, forename);
        this.thirdTimeCredit=false;
    }
    StudentBUT1(String name, String forename, boolean thirdTimeCredit){
        super(name, forename);
        this.thirdTimeCredit=thirdTimeCredit;
    }
    public static int getDefaultDurationStudent1() {
        return DEFAULT_DURATION_STUDENT1;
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
