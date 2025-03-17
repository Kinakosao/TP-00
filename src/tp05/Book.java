package tp05;

public class Book {
    public String code;
    private String title;
    private String author;
    private int publicationYear;
    private int borrower = 0 ;
    
    public Book(String code, String title, String author, int publicationYear) {
        this.code = code;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
    }

    public int getBorrower() {
        return borrower;
    }

    public void setBorrower(int borrower) {
        this.borrower = borrower;
    }

    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Book other = (Book) obj;
        if (code == null) {
            if (other.code != null)
                return false;
        } else if (!code.equals(other.code))
            return false;
        if (title == null) {
            if (other.title != null)
                return false;
        } else if (!title.equals(other.title))
            return false;
        if (author == null) {
            if (other.author != null)
                return false;
        } else if (!author.equals(other.author))
            return false;
        if (publicationYear != other.publicationYear)
            return false;
        return true;
    }

    public String toString() {
        return "Book ["+code + ":" + title + "->" + author + "," + publicationYear + "]";
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    boolean borrow(int borrower){
        if(this.borrower == 0){
            this.borrower=borrower;
            return true;
        }
        return false;
    }

    boolean giveBack(){
        if(this.borrower!=0){
            this.borrower=0;
            return true;
        }
        return false;
    }

    boolean isAvailable(){
        if(this.borrower==0){
            return true;
        }
        return false;
    }



}