import java.util.*;



public class LibraryManager{
    //저장된 책 리스트
    ArrayList<Book> booklist = new ArrayList<>();

    public void checkBook(String inputBookname, String inputAuthor){
        boolean find = false;
        for(Book book : booklist){
            
            String bookname = book.getBookname();
            String author = book.getAuthor();
            Boolean isAvailable = book.getIsAvailable();
            if(bookname.equals(inputBookname) && author.equals(inputAuthor)){

                if(isAvailable){
                    System.out.println("대여가능");
                    book.setIsAvailable(false);
                }
                else{
                    System.out.println("대여중");
                }
                find = true;
            }
         
        }
        if(!find){
            System.out.println("책 정보를 찾을 수 없습니다.");
           
        }
    }

    public void addBook(String inputBookname, String inputAuthor){
        Book book = new Book(inputBookname, inputAuthor, true);
        booklist.add(book);
    }

}
