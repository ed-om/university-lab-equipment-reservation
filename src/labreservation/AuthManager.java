package labreservation;

import java.util.ArrayList;

public class AuthManager {

    private ArrayList<User> users;

    public AuthManager() {
        users = new ArrayList<User>();
    }
    public void registerStudent(String userId, String fullName,
                                String username, String password,
                                String studentId, String department) {

        if (userId == null || userId.trim().isEmpty() ||
            fullName == null || fullName.trim().isEmpty() ||
            username == null || username.trim().isEmpty() ||
            password == null || password.trim().isEmpty() ||
            studentId == null || studentId.trim().isEmpty() ||
            department == null || department.trim().isEmpty()) {

            throw new IllegalArgumentException("All fields are required!");
        }

        if (findUser(username) != null) {
            throw new IllegalArgumentException("Username already exists!");
        }

        for (User user : users) {
            if (user instanceof Student) {
                Student student = (Student) user;

                if (student.getStudentId().equals(studentId)) {
                    throw new IllegalArgumentException("Student ID already exists!");
                }
            }
        }

        Student student = new Student(userId, fullName, username,
                                      password, studentId, department);

        users.add(student);
    }
    public void registerAdmin(String userId, String fullName,
                              String username, String password,
                              String staffId) {

        if (userId == null || userId.trim().isEmpty() ||
            fullName == null || fullName.trim().isEmpty() ||
            username == null || username.trim().isEmpty() ||
            password == null || password.trim().isEmpty() ||
            staffId == null || staffId.trim().isEmpty()) {

            throw new IllegalArgumentException("All fields are required!");
        }

        if (findUser(username) != null) {
            throw new IllegalArgumentException("Username already exists!");
        }

        Admin admin = new Admin(userId, fullName, username,
                                password, staffId);

        users.add(admin);
    }

   
    public User login(String username, String password)
            throws InvalidLoginException {

        if (username == null || username.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {

            throw new InvalidLoginException("Please enter username and password!");
        }

        User user = findUser(username);

        if (user != null && user.checkPassword(password)) {
            return user;
        }

        throw new InvalidLoginException("Invalid username or password!");
    }

    private User findUser(String username) {

        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }

        return null;
    }
    public ArrayList<User> getAllUsers() {
        return new ArrayList<User>(users);
    }
}