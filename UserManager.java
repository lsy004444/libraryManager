import java.util.*;

public class UserManager{
    ArrayList<User> UserList = new ArrayList<>();

    //userList에 있는 변수랑 입력 받은 변수랑 일치하는지 확인
    public void checkUser(String inputId, String inputPw){
        boolean found = false; // 입력 들어온 값이 userlist에 있으면 true로 바뀜. 플래그 역할

        for(User user : UserList){
            String id = user.getId();
            String pw = user.getPassword();
            String name = user.getName();

            if(id.equals(inputId) && pw.equals(inputPw)){
                System.out.print("로그인 되었습니다.");
                found = true;
                break; // 이거 안하면 for문을 제대로 안 돌 수 있음.
            }

            // else{
            //     System.out.print("회원 정보가 없습니다");
            // }
        }
        if(!found){ // !found -> 만약 못 찾은게 참이면
             
                System.out.print("회원 정보가 없습니다");
            
        }
    }

    public void signup(String inputid, String inputpw, String inputname){
        User newUser = new User(inputid, inputpw, inputname);

        UserList.add(newUser);
        System.out.println(inputname+"님의 가입이 완료되었습니다");
    }

    

}