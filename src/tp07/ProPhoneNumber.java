package tp07;
import tdOO.td01.PhoneNumber;

public class ProPhoneNumber{
    private PhoneNumber numbers;
    private UniversityDepartment dept;

    public ProPhoneNumber(String numbers, UniversityDepartment dept){
        this.dept=dept;
        int a = Integer.parseInt(numbers.substring(0,2));
        int b = Integer.parseInt(numbers.substring(2,4));
        this.numbers=new PhoneNumber(33,03,20,this.dept.getDiallingCode(),a,b);
    }

    public UniversityDepartment getDepartment(){
        return this.dept;
    }
//    12.34(IUT)
//303.20.03.12.34(IUT)
    public String internToString(){
        String result ="";
        result=result+this.dept.getDiallingCode()+this.numbers.toString().substring(9,11)+this.numbers.toString().substring(12)+"("+this.dept.getLabelShort()+")";
        return result;
    }

    public String externToString(){
        return numbers.internationalFormat()+" ("+this.dept.getLabelLong()+")";
    }

    public boolean equals(String fourDigits){
        String tmp ="";
        tmp=tmp+this.numbers.toString().substring(9,11)+this.numbers.toString().substring(12);
        return tmp.equals(fourDigits);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        ProPhoneNumber other = (ProPhoneNumber) obj;
        if (numbers == null) {
            if (other.numbers != null)
                return false;
        } else if (!numbers.equals(other.numbers))
            return false;
        if (dept != other.dept)
            return false;
        return true;
    }



    
} 