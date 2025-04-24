package tpQU.tp03;

public class Student2 extends Student {
    private final static int DEFAULT_DURATION_STUDENT2 = 30;


    Student2(String name, String forename){
        super(name, forename);
    }
    Student2 (String name, String forename, boolean thirdTimeCredit){
        super(name, forename,thirdTimeCredit);
    }
    @Override
    public int getDefaultDuration() {
        return this.DEFAULT_DURATION_STUDENT2;
    }
    public int getDuration() {
        if(this.thirdTimeCredit)return this.DEFAULT_DURATION_STUDENT2*(1+(1/3));
        else return this.DEFAULT_DURATION_STUDENT2;
    }

    @Override
    public String toString(){
        return super.toString() +" ("+ this.getDuration()+") ";
    }
}
