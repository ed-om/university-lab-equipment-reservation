package labreservation;

public class Student extends User {

    private String studentId;
    private String department;

    public Student(String userId, String fullName, String username,
                   String password, String studentId, String department) {

        super(userId, fullName, username, password);

        this.studentId = studentId;
        this.department = department;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String getRole() {
        return "STUDENT";
    }
}