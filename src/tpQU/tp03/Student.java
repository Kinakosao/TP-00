public abstract class Student extends Person {
    protected boolean thirdTimeCredit;
    
    public Student(String name, String forename) {
        super(name, forename);
        this.thirdTimeCredit=false;
    }

    public Student(String name, String forename,boolean thirdTimeCredit){
        super(name, forename);
        this.thirdTimeCredit=thirdTimeCredit;
    }
    public abstract int getDefaultDuration();

    public abstract int getDuration();

    @Override
    public String toString(){
        return super.toString() +" ("+this.getDuration()+")";
    }   
}