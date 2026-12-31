package labreservation;
import javax.swing.*;
import java.awt.*;
public class LoginPanel extends JPanel {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JLabel messageLabel;
    private AuthManager authManager;
    public LoginPanel(AuthManager authManager) {
        this.authManager = authManager;
        setLayout(new GridLayout(4, 2, 10, 10));
                add(new JLabel("Username:"));
        usernameField = new JTextField();
        add(usernameField);
        add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        add(passwordField);       
        loginButton = new JButton("Login");
        add(loginButton);
        messageLabel = new JLabel("Enter your login details.");
        add(messageLabel);
        loginButton.addActionListener(e -> login());
    }
    private void login() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        try {
            User user = authManager.login(username, password);
            messageLabel.setText(
                "Welcome " + user.getFullName() +
                "! Role: " + user.getRole()
            );
        } catch (InvalidLoginException e) {
            messageLabel.setText(e.getMessage());
        }
    }
}