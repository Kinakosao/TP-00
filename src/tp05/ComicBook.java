package tp05;

public class ComicBook extends Book {
    private String illustrator;

    ComicBook(String code, String title, String author, int publicationYear, String illustrator){
        super(code, title, author, publicationYear);
        this.illustrator=illustrator;
    }

    public String toString() {
        return "ComicBook["+code + ":" + getTitle() + "->" + getAuthor() + "," + getPublicationYear()+","+illustrator+"]";
    }


}
