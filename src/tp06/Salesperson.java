package tp06;

import java.time.LocalDate;

public abstract class Salesperson extends Employee {
    private double turnover;
    private static double objective= 10000.0;

    public Salesperson(String name, LocalDate hiringDate, double turnover) {
        super(name, hiringDate);
        this.turnover = turnover;
    }

    public double getTurnover(){
        return this.turnover;
    }
    public double getObjective(){
        return objective;
    }

    @Override
    public String toString() {
        return super.toString() +" Chiffre affaire = " + turnover ;
    }

    public boolean objectiveFulfilled(){
        return Salesperson.objective <= this.turnover;
    }

}
