package labreservation;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class AdminDashboardPanel extends JPanel {
    public AdminDashboardPanel(User user, AdminManager adminManager, JPanel resourcePanel) {
        setLayout(new BorderLayout());

        if (!adminManager.isAdmin(user)) {
            add(new JLabel("Access denied. Admins only."), BorderLayout.CENTER);
            return;
        }

        JLabel summary = new JLabel(adminManager.getSystemSummary());
        JButton update = new JButton("Refresh summary");
        update.addActionListener(e -> summary.setText(adminManager.getSystemSummary()));

        JPanel home = new JPanel();
        home.add(summary);
        home.add(update);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Summary", home);
        tabs.addTab("Requests", new AdminPanel(adminManager));
        tabs.addTab("Resources", resourcePanel);
        add(tabs, BorderLayout.CENTER);
    }
}
