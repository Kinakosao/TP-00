package tp05;

public class UseLibrary {
    public static void main(String[] args) {
        Book book1=new Book("H2G2","The Hitchhiker’s Guide to the Galaxy","D.Adams",1979);
        Book book2=new Book("FLTL","Flatland","E.Abbott",1884);
        Book book3=new Book("REU","The Restaurant at the End of the Universe","D. Adams",1980);
        Library catalog = new Library();
        catalog.addBook(book1);
        catalog.addBook(book2);
        catalog.addBook(book3);
        System.out.println(book1);
        System.out.println(catalog);
        String t="true";
        String f="false";
        int first =42;
        int second =404;
        System.out.println("Borrowings list\nInitially -->");
        if(book1.borrow(first)) System.out.println(t+"--> (H2G2)--42");
        if(!book1.borrow(second)) System.out.println(f+"--> (H2G2)--42");
        if(book3.borrow(second))System.out.println(t+"--> (H2G2)--42(REU)--404");
        if(book2.borrow(first))System.out.println(t+"--> (H2G2)--42(FLTL)--42(REU)--40");
        ComicBook comic=new ComicBook("LeuG","Léonard est un Génie","Bob de Groot",1977,"Turk");
        System.out.println(comic);
        catalog.addBook(comic);
        System.out.println(catalog);


    }
}
