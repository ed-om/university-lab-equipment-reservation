package labreservation;

public class Admin extends User {

    private String staffId;

    public Admin(String userId, String fullName, String username,
                 String password, String staffId) {

        super(userId, fullName, username, password);

        this.staffId = staffId;
    }

    public String getStaffId() {
        return staffId;
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }
}