
package labreservation;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ResourcePanel extends JPanel {
    private ResourceManager manager;
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField searchField;

    public ResourcePanel(ResourceManager manager) {
        this.manager = manager;
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Laboratory & Equipment Catalogue");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
            new String[]{"ID", "Name", "Location", "Type", "Details"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout());

        searchField = new JTextField(15);
        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");
        JButton addButton = new JButton("Add Resource");
        JButton removeButton = new JButton("Remove Resource");

        bottomPanel.add(searchField);
        bottomPanel.add(searchButton);
        bottomPanel.add(showAllButton);
        bottomPanel.add(addButton);
        bottomPanel.add(removeButton);

        add(bottomPanel, BorderLayout.SOUTH);

        searchButton.addActionListener(e -> searchResources());
        showAllButton.addActionListener(e -> refreshTable());
        addButton.addActionListener(e -> addResource());
        removeButton.addActionListener(e -> removeResource());

        refreshTable();
    }

    private void refreshTable() {
        displayResources(manager.getAllResources());
    }

    private void searchResources() {
        String keyword = searchField.getText();
        displayResources(manager.searchResources(keyword));
    }

    private void displayResources(ArrayList<Resource> resources) {
        tableModel.setRowCount(0);

        for (Resource r : resources) {
            tableModel.addRow(new Object[]{
                r.getResourceId(),
                r.getName(),
                r.getLocation(),
                r.getResourceType(),
                r.getDetails()
            });
        }
    }

    private void addResource() {
        String[] types = {"Laboratory", "Equipment"};

        String type = (String) JOptionPane.showInputDialog(
            this, "Select resource type:", "Add Resource",
            JOptionPane.QUESTION_MESSAGE, null, types, types[0]
        );

        if (type == null) return;

        String id = JOptionPane.showInputDialog(this, "Enter Resource ID:");
        if (id == null || id.trim().isEmpty()) return;

        String name = JOptionPane.showInputDialog(this, "Enter Resource Name:");
        if (name == null || name.trim().isEmpty()) return;

        String location = JOptionPane.showInputDialog(this, "Enter Location:");
        if (location == null || location.trim().isEmpty()) return;

        Resource resource;

        if (type.equals("Laboratory")) {
            String capacityInput = JOptionPane.showInputDialog(this, "Enter Capacity:");
            if (capacityInput == null) return;

            try {
                int capacity = Integer.parseInt(capacityInput);
                String labType = JOptionPane.showInputDialog(this, "Enter Lab Type:");
                if (labType == null || labType.trim().isEmpty()) return;

                resource = new Laboratory(id, name, location, capacity, labType);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Capacity must be a number.");
                return;
            }

        } else {
            String equipmentType = JOptionPane.showInputDialog(this, "Enter Equipment Type:");
            if (equipmentType == null || equipmentType.trim().isEmpty()) return;

            String condition = JOptionPane.showInputDialog(this, "Enter Condition:");
            if (condition == null || condition.trim().isEmpty()) return;

            resource = new Equipment(id, name, location, equipmentType, condition);
        }

        if (manager.addResource(resource)) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Resource added successfully.");
        } else {
            JOptionPane.showMessageDialog(this, "Resource ID already exists.");
        }
    }

    private void removeResource() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a resource.");
            return;
        }

        String id = tableModel.getValueAt(selectedRow, 0).toString();

        int confirm = JOptionPane.showConfirmDialog(
            this, "Remove this resource?", "Confirm Removal",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (manager.removeResource(id)) {
                refreshTable();
                JOptionPane.showMessageDialog(this, "Resource removed successfully.");
            }
        }
    }
}
