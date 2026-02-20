public class User {
    
    //변수 선언
    private String id;
    private String password;
    private String name;

    //ArrayList<User> UserList = new ArrayList<>(); -> UserManager에서 선언

    //생성자 선언
    public User(String id, String password, String name){
        this.id = id;
        this.password = password;
        this.name = name;
    }

    //getter 선언. setter는 값을 변경할 필요가 없기 때문에 선언X
    public String getId(){
        return id;
    }

    public String getPassword(){
        return password;
    }

    public String getName(){
        return name;
    }


}
