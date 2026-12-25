package labreservation;
import java.util.ArrayList;
public class AuthManager {
    private ArrayList<user> users;
    public AuthManager(){
        users = new ArrayList<user>();
    }
    public void registerStudent(String username, String password){
        if(findUser(username)!=null){
            System.out.println("Username already exists.");
            return;
        }
        users.add(new student(username,password));
        System.out.println("Student registered successfully."); 
    }
    public void registerAdmin(String username, String password){
        if(findUser(username)!=null){
            System.out.println("Username already exists.");
            return;
        }
        users.add(new Admin(username,password));
        System.out.println("Admin registered successfully."); 
    }
    public user login(String username, String password)
     throws InvalidLoginException{
        user user = findUser(username);
        if(user!=null && user.checkPassword(password)){
            return user;
        }
        throw new InvalidLoginException("Invalid username or password.");
    }
    private user findUser(String username){
        for(user user: users){
            if(user.getUsername().equals(username)){
                return user;
            }
        }
        return null;
    }
    public ArrayList<user> getUsers(){
        return new ArrayList<user>(users);
    }
}

