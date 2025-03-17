package tp05;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> catalog ;

    public Library(){
        this.catalog = new ArrayList<Book>();
    }

    public Library(ArrayList<Book> catalog) {
        this.catalog = catalog;
    }

    public Book getBook(String code){
        for(int i =0; i< this.catalog.size();i++){
            if(this.catalog.get(i).getCode().equals(code)){
                return this.catalog.get(i);
            }
        }
        return null;
    }

    public boolean addBook(Book b){
        return this.catalog.add(b);
    }
    public boolean removeBook(String aCode){
        for(int i=0;i<this.catalog.size();i++){
            if(this.catalog.get(i).getCode().equals(aCode)){
                this.catalog.remove(i);
                return true;
            }
        }
        return false;
    }


    public boolean removeBook(Book b){
        return this.catalog.remove(b);
    }

    public String toString(){
        String resultat="Display of the library :\n";
        for(int i=0;i < this.catalog.size();i++){
            resultat += "\n";
            resultat += this.catalog.get(i).toString();
        }
        return resultat;
    }

    String borrowings(){
        String resultat="Book reserved :\n";
        for(int i =0; i< this.catalog.size();i++){
            if(this.catalog.get(i).getBorrower() != 0){
                resultat += this.catalog.get(i).toString();
            }
        }
        return resultat;
    }

    boolean borrow(String code, int borrower){
        for(int i =0; i<this.catalog.size();i++){
            if(this.catalog.get(i).getCode().equals(code)){
                return this.catalog.get(i).borrow(borrower);
            }
        }
        return false;
    }

    boolean giveBack(String code){
        for(int i =0; i<this.catalog.size();i++){
            if(this.catalog.get(i).getCode().equals(code)){
                return this.catalog.get(i).giveBack();
            }
        }
        return false;
    }
}
