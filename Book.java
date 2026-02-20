
public class Book {
    private String bookname;
    private String author;
    private boolean isAvailable;

    public Book(String bookname, String author, boolean isAvailable){
        this.bookname = bookname;
        this.author = author;
        this.isAvailable = isAvailable;
    }

    public String getBookname(){
        return bookname;
    }

    public String getAuthor(){
        return author;
    }

    public boolean getIsAvailable(){
        return isAvailable;
    }

    //setter 추가 설정(대여중 표시)
    public void setIsAvailable(boolean isAvailable){
        this.isAvailable = isAvailable;
    }
}

