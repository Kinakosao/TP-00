public class Person {
    private String name;
    private String forename;
    
    
    public Person(String name, String forename){
        this.name = name;
        this.forename = forename;
    }


    public String getName() {
        return name;
    }


    public String getForename() {
        return forename;
    }

    public String toString() {
        return this.forename +" "+ this.name ;
    }



}
