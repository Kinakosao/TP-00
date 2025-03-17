package tp04;

public class Student{
    private Person pers;
    private double[] grades;

    private Student(Person pers, double[] grades){
        this.pers=pers;
        this.grades=grades;
    }
    public Student(String forename, String name, double[] grades){
        this(new Person(forename,name),grades);
    }

    public Student(String forename, String name, double grade){
        this(forename,name,new double[]{grade});
    }

    public String getForename(){
        return this.pers.getForename();
    }
    public String getName(){
        return this.pers.getName();
    }
    
    public void setForename(String forename){
        this.pers.setForename(forename);
    }
    public void setName(String name){
        this.pers.setName(name);
    }

    public double[] getGrades(){
        return this.grades;
    }

    public void setGrades(double[] grades){
        this.grades=grades;
    }

    public String toString(){
            String result= this.pers.toString() +" = [";
        // String result= "Student ["+this.pers.getID+": "+this.pers.getForename+" "+this.pers.getName+" = [";
        for(int i =0;i<this.grades.length;i++){
            result=result+grades[i]+", ";
        }
        result=result + "] ]";
        return result;
    }

    public boolean equals(Object obj){
        if(this == obj) return true;
        if(obj == null) return false;
        if(this.getClass() != obj.getClass()) return false;
        Student other=(Student) obj;
        if(!this.pers.equals(other.pers))return false;
        for (int i=0;i<grades.length;i++){
            if(this.grades[i]!=other.grades[i])return false;
        }
        return true;
    }   

    public double getAverage(){
        double resultat=0;
        if(this.grades.length== 0 ) return resultat;
        for(int i =0;i<this.grades.length;i++){
            resultat += this.grades[i];
        }
        resultat=resultat/this.grades.length;
        return resultat;
    }
    
    public void addGrade(double aGrade){
        double[] resultat=new double[(this.grades.length)+1];
        for(int i=0; i<this.grades.length;i++){
            resultat[i]=this.grades[i];
        }
        resultat[(this.grades.length)+1]= aGrade;
        this.setGrades(resultat);
    }
    


} 