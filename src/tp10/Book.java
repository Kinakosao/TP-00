package tp10;

class Book{
    String author;
    String title;
    int year;


    Book(String author,String title,int year){
        this.author=author;
        this.title=title;
        this.year=year;
    }

    public String toString(){
        return author+";"+title+";"+year ;
    }
    boolean isOldest(Book other){
        if(this.year<other.year){
            return false;
        }else{
            return true;
        }
    }
}