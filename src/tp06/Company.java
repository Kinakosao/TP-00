package tp06;

import java.time.LocalDate;
import java.util.ArrayList;

public class Company{
    private ArrayList<Employee> staff;

    public Company(){
        staff=new ArrayList<Employee>();
    }
    public void addEmployee(Employee employe){
        this.staff.add(employe);
    }    
    public void removeEmployee(int i){
        this.staff.remove(i);
    }

    public void removeEmployee(Employee employe){
        this.staff.remove(employe);
    }

    public String toString(){
        String resultat="";
        resultat += "size of the compangy = " + this.staff.size() +" \n";
        for(int i =0 ; i< this.staff.size();i++){
            resultat += this.staff.get(i).toString() +"\n";
        }
        return resultat;
    }


    public int getNbEmployee(){
        int result=0;
        for(int i = 0; i < this.staff.size();i++){
            if(this.staff.get(i) instanceof Employee) result++;
        }
        return result;
    }
    public int getNbSalesPerson(){
        int result=0;
        for(int i = 0; i < this.staff.size();i++){
            if(this.staff.get(i) instanceof Salesperson) result++;
        }
        return result;
    }

    public int getNbWorker(){
        int result=0;
        for(int i =0; i< this.staff.size();i++){
            if(this.staff.get(i) instanceof Worker) result++;
        }
        return result;
    }


    public void firing(LocalDate fatefulDate) {
        int i = 0;
        while (i < this.staff.size()) {
                if (this.staff.get(i).gethiringDate().isAfter(fatefulDate)) {
                    this.removeEmployee(this.staff.get(i));
                } else {
                    i++;
                }
            }
        }
        


        //for(int i =0; i < this.staff.size();i++){
          //  if(this.staff.get(i).gethiringDate().isAfter(fatefulDate)){
            //    this.removeEmployee(this.staff.get(i));
              //  i--;   
            //}
        //}
    

        public void firing() {
            int i = 0;
            while (i < this.staff.size()) {
                if (!this.staff.get(i).objectiveFulfilled()) {
                    this.removeEmployee(this.staff.get(i));
                } else {
                    i++;  
                }
            }
        }
        



        //for(int i =0;i< this.staff.size();i++){
          //  if(!this.staff.get(i).objectiveFulfilled()){
            //    this.removeEmployee(this.staff.get(i));
              //  i--;
            //}
        //}

}
