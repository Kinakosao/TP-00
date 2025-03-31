package tp04;

class StudentAbs{
    private Student etu;
    private int nbAbscence;

    StudentAbs(String forename, String name,double[] grades, int nbAbscence){
        this.nbAbscence=nbAbscence;
        this.etu.Student(forename,name,grades);
    }

    StudentAbs(String forename,String name, double grades,int nbAbscence){
        this.nbAbscence=nbAbscence;
        this.etu.Student(forename,name,grades);
    }

    public String toString(){
        return this.etu.toString()+" nbAbs = "+nbAbscence;
    }
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(obj == null) return false;
        if(this.getClass() != obj.getClass()) return false;
        StudentAbs other=(StudentAbs) obj;
        if(!this.etu.equals(other.pers))return false;
        if(this.nbAbscence !=other.nbAbscence)return false;
        return true;
    }

    public String getname(){
        return this.etu.getName();
    }
    public String getForename(){
        return this.etu.getForename();
    }
    public double[] getGrades(){
        return this.etu.getGrades();
    }
    public int getNbAbscence(){
        return this.nbAbscence;
    }

    public void setName(String name){
        this.etu.setName(name);
    }

    public void setForename(String name){
        this.etu.setForename(name);
    }

    public void setGrades(){
        this.etu.setGrades()
    }

    boolean warning(int thresholdAbs, double thresholdAvg){
        if(this.etu.getAverage()<= thresholdAvg)return true;
        if(this.nbAbscence >= thresholdAbs)return true ;
        return false;

    }
}