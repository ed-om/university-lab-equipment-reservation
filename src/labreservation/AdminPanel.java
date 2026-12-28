package labreservation;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class AdminPanel extends JPanel {
    private AdminManager adminManager;
    private DefaultTableModel model;

        public AdminPanel(AdminManager adminManager) {
            this.adminManager = adminManager;

            setLayout(new BorderLayout());
            String[] columns = {"ID", "STUDENT", "RESOURCE", "DATE", "TIME", "STATUS"};
            model = new DefaultTableModel(columns, 0);
            JTable table = new JTable(model);
            add(new JScrollPane(table), BorderLayout.CENTER); 
        }
}
