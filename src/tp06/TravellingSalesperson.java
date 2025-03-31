package tp06;

import java.time.LocalDate;

public class TravellingSalesperson extends Salesperson {
    private final static double PERCENTAGE= 0.4;
    private final static int BONUS= 800;


    public TravellingSalesperson(String name ,LocalDate hiringDate,double turnover){
        super(name, hiringDate, turnover);
    }

    @Override
    public String getTitle() {
        return "Salesperson";
    }

    @Override
    public double getWages() {
        return BONUS+(PERCENTAGE*this.getTurnover());
    }

   

}
