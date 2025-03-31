package tp06;
import java.time.LocalDate;

public abstract class Employee{
    private String name;
    private LocalDate hiringDate;

    public Employee(String name, LocalDate hiringDate) {
        this.name = name;
        this.hiringDate = hiringDate;
    }

    public String getName() {
        return name;
    }

    public LocalDate gethiringDate(){
        return hiringDate;
    }

    public abstract String getTitle();
    

    public abstract double getWages();

    public String toString() {
        return this.getTitle() +" , " + name + " , " + hiringDate+ " , "+ getWages();
    }
    public abstract boolean objectiveFulfilled();
}