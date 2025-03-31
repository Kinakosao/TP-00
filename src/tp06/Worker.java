package tp06;
import java.time.LocalDate;

public class Worker extends Employee {
    
    private final static double BY_UNIT=5;
    private int units;
    private static int objective= 1000;

    public Worker(String name,LocalDate hiringDate,int units){
        super(name, hiringDate);
        this.units=units;
    }
    @Override
    public double getWages() {
        return units*BY_UNIT;
    }

    @Override
    public String getTitle() {
        return "Worker";
    }

    public boolean objectiveFulfilled(){
        return Worker.objective <= this.units;
    }
}