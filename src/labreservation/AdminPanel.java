package labreservation;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import javax.swing.JOptionPane;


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
            JButton approve = new JButton("Approve");
            JButton reject = new JButton("Reject");
            approve.addActionListener(e -> process(table, true));
            reject.addActionListener(e -> process(table, false));
            JPanel buttons = new JPanel();
            buttons.add(approve);
            buttons.add(reject);
            add(buttons, BorderLayout.SOUTH);
            refresh(); 
        }
private void process(JTable table, boolean approve) {
    int row = table.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Select a request first.");
        return;
    }
    String id = (String) model.getValueAt(row, 0);
    try {
        if (approve) {
            adminManager.approveReservation(id);
        } else {
            adminManager.rejectReservation(id);
        }
        JOptionPane.showMessageDialog(this, approve ? "Request approved." : "Request rejected.");
    } catch (InvalidReservationException ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage());
    }
    refresh();
}

public void refresh() {
    model.setRowCount(0);
    for (Reservation r : adminManager.getPendingReservations()){
        model.addRow(new Object[] {
            r.getReservationId(),
            r.getStudent().getFullName(),
            r.getResource().getName(),
            r.getDate(),
            r.getStartTime() + "-" + r.getEndTime(),
            r.getStatus()
        });
        }
    }
}
