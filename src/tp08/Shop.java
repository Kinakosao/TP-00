package tp08;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Shop {
    private ArrayList<Shelf> shelving;
    

    public Shop(ArrayList<Shelf> shelving){
        this.shelving=shelving;
    }
    public Shop(){
        this(new ArrayList<Shelf>());
    }

    public String toString(){
        String result="";
        for(int i = 0 ; i <this.shelving.size();i++){
            result = result + this.shelving.get(i).toString() + "\n";
        }
        return result;
    }


    public List<Shelf> getShelving(){
        return this.shelving;
    }



    private ArrayList<IProduct> tidyadd(ArrayList<IProduct> product,int nbshelf){
        ArrayList<IProduct> tmp= new ArrayList<IProduct>(product);
        while(this.shelving.get(nbshelf).add(tmp.get(0))){
            tmp.remove(0);
            if(tmp.isEmpty()){
                return tmp;
            }
        }
        return tmp;
    }
    public void tidy(ArrayList<IProduct> aStock){
        ArrayList<IProduct> tmp = new ArrayList<>(aStock);
        for(int i=0;i<this.shelving.size();i++){
            tmp=tidyadd(tmp, i);
            }
        }

        ArrayList<IProduct> closeBestBeforeDate(int nbDays){
            ArrayList<IProduct> resultat = new ArrayList<IProduct>();
            LocalDate maxDay= LocalDate.now().plusDays(nbDays);
            for(int i =0; i<this.shelving.size();i++){
                for(int t = 0;t < this.shelving.get(i).shelves.size();i++){
                    if (this.shelving.get(i).isRefrigerated()){
                        for(int j=0;j<this.shelving.get(i).) // je me suis perdu a partir de la
                    }
                }
               }
        }
    
}
