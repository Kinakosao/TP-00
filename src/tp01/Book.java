package tp01;

class Book{
    String author;
    String title;
    int year;


    Book(String a,String b,int c){
        this.author=a;
        this.title=b;
        this.year=c;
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