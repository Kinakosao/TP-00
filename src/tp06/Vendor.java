package tp06;

import java.time.LocalDate;

public class Vendor extends  Salesperson{
    private final static double PERCENTAGE= 0.2;
    private final static int BONUS = 200;

    public Vendor(String name, LocalDate hiringDate,double turnover){
        super(name,hiringDate,turnover);
    }
    @Override
    public String getTitle() {
        return "Vendor";
    }

    
    @Override
    public double getWages() {
        return BONUS+ (this.getTurnover()*PERCENTAGE);
    }


}
