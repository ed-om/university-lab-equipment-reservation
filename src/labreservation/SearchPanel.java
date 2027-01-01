package labreservation;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 * GUI panel for searching resources, filtering results by availability,
 * and checking whether a specific resource is free for a selected date and time.
 *
 * Author: Fikirte
 */
public class SearchPanel extends JPanel {

    private final AvailabilityManager availabilityManager;

    private JTextField keywordField;
    private JComboBox<String> typeCombo;
    private JTextField locationField;
    private JCheckBox availableOnlyCheck;

    private JTextField dateField;
    private JTextField startTimeField;
    private JTextField endTimeField;
    private JTextField resourceIdField;

    private DefaultTableModel tableModel;
    private JTable table;
    private JLabel statusLabel;

    public SearchPanel(AvailabilityManager availabilityManager) {
        if (availabilityManager == null) {
            throw new IllegalArgumentException("AvailabilityManager cannot be null.");
        }
        this.availabilityManager = availabilityManager;

        setLayout(new BorderLayout(10, 10));
        initComponents();
        performSearch();
    }

    private void initComponents() {
        // Top header + search & availability filter controls
        JPanel northPanel = new JPanel(new GridLayout(3, 1, 5, 5));

        JLabel title = new JLabel("Search & Availability");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        northPanel.add(title);

        JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        keywordField = new JTextField(12);
        typeCombo = new JComboBox<>(new String[]{"All", "Laboratory", "Equipment"});
        locationField = new JTextField(10);
        availableOnlyCheck = new JCheckBox("Filter by availability");
        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");

        searchBar.add(new JLabel("Keyword:"));
        searchBar.add(keywordField);
        searchBar.add(new JLabel("Type:"));
        searchBar.add(typeCombo);
        searchBar.add(new JLabel("Location:"));
        searchBar.add(locationField);
        searchBar.add(availableOnlyCheck);
        searchBar.add(searchButton);
        searchBar.add(showAllButton);
        northPanel.add(searchBar);

        JPanel slotBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        dateField = new JTextField(10);
        startTimeField = new JTextField(6);
        endTimeField = new JTextField(6);
        resourceIdField = new JTextField(8);
        JButton checkButton = new JButton("Check Availability");

        slotBar.add(new JLabel("Date (YYYY-MM-DD):"));
        slotBar.add(dateField);
        slotBar.add(new JLabel("Start (HH:MM):"));
        slotBar.add(startTimeField);
        slotBar.add(new JLabel("End (HH:MM):"));
        slotBar.add(endTimeField);
        slotBar.add(new JLabel("Resource ID:"));
        slotBar.add(resourceIdField);
        slotBar.add(checkButton);
        northPanel.add(slotBar);

        add(northPanel, BorderLayout.NORTH);

        // Center table matching ResourcePanel columns
        tableModel = new DefaultTableModel(
                new String[]{"ID", "Name", "Location", "Type", "Details"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow != -1) {
                    resourceIdField.setText(tableModel.getValueAt(selectedRow, 0).toString());
                }
            }
        });

        add(new JScrollPane(table), BorderLayout.CENTER);

        // Bottom status bar
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusLabel = new JLabel("Enter a keyword to search or provide date and time to check availability.");
        bottomPanel.add(statusLabel);
        add(bottomPanel, BorderLayout.SOUTH);

        // Button event handlers
        searchButton.addActionListener(e -> performSearch());
        showAllButton.addActionListener(e -> resetAndShowAll());
        checkButton.addActionListener(e -> checkSelectedResourceAvailability());
    }

    public void performSearch() {
        String keyword = keywordField.getText();
        String type = (String) typeCombo.getSelectedItem();
        String location = locationField.getText();

        try {
            ArrayList<Resource> results;

            if (availableOnlyCheck.isSelected()) {
                LocalDate date = parseDate(dateField.getText());
                LocalTime start = parseTime(startTimeField.getText());
                LocalTime end = parseTime(endTimeField.getText());

                results = availabilityManager.searchAvailableResources(
                        keyword, type, location, date, start, end);
                displayResources(results);

                if (results.isEmpty()) {
                    statusLabel.setText("No available resources found for " + date + " (" + start + "-" + end + ").");
                } else {
                    statusLabel.setText("Found " + results.size() + " available resource(s).");
                }
            } else {
                results = availabilityManager.searchResources(keyword, type, location);
                displayResources(results);

                if (results.isEmpty()) {
                    statusLabel.setText("No matching resources found.");
                } else {
                    statusLabel.setText("Found " + results.size() + " matching resource(s).");
                }
            }
        } catch (InvalidReservationException ex) {
            statusLabel.setText("Invalid input: " + ex.getMessage());
        }
    }

    private void resetAndShowAll() {
        keywordField.setText("");
        typeCombo.setSelectedIndex(0);
        locationField.setText("");
        availableOnlyCheck.setSelected(false);
        performSearch();
    }

    private void checkSelectedResourceAvailability() {
        try {
            String resourceId = resourceIdField.getText();
            if (resourceId == null || resourceId.trim().isEmpty()) {
                statusLabel.setText("Please select a resource from the table or enter a Resource ID.");
                return;
            }

            LocalDate date = parseDate(dateField.getText());
            LocalTime start = parseTime(startTimeField.getText());
            LocalTime end = parseTime(endTimeField.getText());

            boolean available = availabilityManager.isResourceAvailable(
                    resourceId.trim(), date, start, end);

            if (available) {
                statusLabel.setText("AVAILABLE: " + resourceId.trim() + " is free on "
                        + date + " from " + start + " to " + end + ".");
            } else {
                statusLabel.setText("UNAVAILABLE: " + resourceId.trim() + " has a conflict on "
                        + date + " between " + start + " and " + end + ".");
            }
        } catch (InvalidReservationException ex) {
            statusLabel.setText("Invalid input: " + ex.getMessage());
        }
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

    private LocalDate parseDate(String value) throws InvalidReservationException {
        String text = (value == null) ? "" : value.trim();
        if (text.isEmpty()) {
            throw new InvalidReservationException("Date is required (format: YYYY-MM-DD).");
        }
        try {
            return LocalDate.parse(text);
        } catch (DateTimeParseException ex) {
            throw new InvalidReservationException("Invalid date format. Please use YYYY-MM-DD (e.g. 2026-05-16).");
        }
    }

    private LocalTime parseTime(String value) throws InvalidReservationException {
        String text = (value == null) ? "" : value.trim();
        if (text.isEmpty()) {
            throw new InvalidReservationException("Time is required (format: HH:MM).");
        }
        try {
            return LocalTime.parse(text);
        } catch (DateTimeParseException ex) {
            throw new InvalidReservationException("Invalid time format. Please use HH:MM (e.g. 09:00).");
        }
    }
}