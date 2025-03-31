package tp03;
import java.time.LocalDate;
import java.util.Random;
import java.time.temporal.ChronoUnit;


class UseLocalDate{

    public static void main(String[] args){
        Random rand=new Random();
        LocalDate d1=LocalDate.now();
        LocalDate d2=LocalDate.of(2006,8,2);
        System.out.println("today's date: " + d1);
        System.out.println("birthday date: " + d2);
        LocalDate d3=LocalDate.ofYearDay((d1.getYear()-rand.nextInt(31)),(rand.nextInt(365)+1));
        System.out.println("Random date: " + d3);
        if(d2.compareTo(d3)<0)System.out.println("d2 is the most ancien");
        else System.out.println("d3 is the most ancient");
        LocalDate d4=d1.plusDays(7);
        System.out.println("today's +7days date: " + d4);
        long tmpd5 =d1.until(d2,ChronoUnit.YEARS);
        
    }
}