public class Student1 extends Person {
    final static int DEFAULT_DURATION_STUDENT1 = 20 ;
    private boolean thirdTimeCredit;


    Student1(String name, String forename){
        super(name,forename);
        this.thirdTimeCredit =false;
    }
    Student1(String name, String forename, boolean thirdTimeCredit){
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

    @Override
    public String toString(){
        return super.toString() + " ("+this.getDuration()+")";
    }

}
