package labreservation;

public class student extends user{
    public student(String username, String password){
        super(username,password);
    }
    @Override
    public String getRole(){
        return "student";
    }
    }
