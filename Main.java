import java.util.*;

public class Main {
    public static void main(String[] args){
        UserManager manager = new UserManager();
        LibraryManager bookmanager = new LibraryManager();
        boolean isLoggined = false;
        while(true){
            Scanner sc = new Scanner(System.in);
            System.out.print("1. 회원가입 2. 로그인 3. 종료");

            if(isLoggined){
                System.out.print("4. 도서 등록 5. 도서 대여");
            }
            int num =  sc.nextInt();
            switch (num){
                case 1 :
                    //회원가입
                    System.out.println("회원가입 아이디, 비밀번호, 닉네임을 입력하시오: ");
                    String inputId = sc.next();
                    String inputPw = sc.next();
                    String inputName = sc.next();
                    manager.signup(inputId,inputPw,inputName);
                    break;

                case 2 :
                    System.out.println("로그인 아이디, 비밀번호를 입력하시오: ");
                    inputId = sc.next();
                    inputPw = sc.next();
                    manager.checkUser(inputId, inputPw);
                    isLoggined = true;
                    break;

                case 3 :
                    //break; return 써야 switch 문과 while문까지 한번에 종료
                    return; 

                case 4 :
                    System.out.println("새로 등록 할 도서의 제목과 작가 이름을 입력하시오: ");
                    String inputBookName = sc.next();
                    String inputAuthor = sc.next();
                    bookmanager.addBook(inputBookName, inputAuthor);
                    System.out.println("등록 되었습니다.");
                    break;
                case 5 :
                    System.out.println("대여를 희망하는 도서 제목과 작가 이름을 입력하시오: ");
                    String inputbName = sc.next();
                    String inputAu = sc.next();
                    bookmanager.checkBook(inputbName, inputAu);
                    break;


            }
        }
    }
}
