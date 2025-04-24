package tpQU.tp03;

public abstract class  Student extends Person{
    boolean thirdTimeCredit;
    
    Student(String name, String forename, boolean thirdTimeCredit){
        super(name, forename);
        this.thirdTimeCredit=thirdTimeCredit;
    }
    Student(String name, String forename){
        super(name,forename);
        this.thirdTimeCredit=false;
    }
    abstract public int getDefaultDuration();
    abstract public int getDuration();
        public String toString(){
        return super.toString();
    }
}
