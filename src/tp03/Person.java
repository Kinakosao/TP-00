package tp04;

public class Person{

    private final int ID;
    private String forename;
    private String name;
    private static int count=0;

    Person(String forename, String name){
        this.forename=forename;
        this.name=name;
        this.ID=Person.count++;
    }

    public String getForename(){
        return this.forename;
    }
    public String getName(){
        return this.name;
    }

    public int getID(){
        return this.ID;
    }
    public void setForename(String forename){
        this.forename=forename;
    }

    public void setName(String name){
        this.name=name;
    }

    public String toString(){
        return this.ID+" : "+ this.forename +" "+ this.name;
    }

    public boolean equals(Object obj){
        if(this == obj) return true; 
        if (obj == null) return false;
        if(this.getClass() != obj.getClass()) return false;
        Person other=(Person) obj;
        if(this.forename == null){
            if(other.forename != null) return false;
        }
        if(!this.forename.equals(other.forename))return false;
        if(this.name == null){
            if(other.name == null)return false;
        }
        if(!this.name.equals(other.name))return false;
        return true;

    }


}