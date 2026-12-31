package labreservation;

import resource.Resource;
import resource.ResourceManager;
import resource.ResourcePanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentDashboardPanel extends JPanel {

    private Student student;
    private ResourceManager resourceManager;
    private ReservationManager reservationManager;

    private CardLayout cardLayout;
    private JPanel contentPanel;

    private DefaultTableModel tableModel;
    private JTable historyTable;
    private JLabel historyMessage;

    private static final String CATALOGUE = "CATALOGUE";
    private static final String RESERVATION = "RESERVATION";
    private static final String HISTORY = "HISTORY";

    public StudentDashboardPanel(
            Student student,
            ResourceManager resourceManager,
            ReservationManager reservationManager) {

        if (student == null || resourceManager == null
                || reservationManager == null) {
            throw new IllegalArgumentException(
                    "Student and managers cannot be null."
            );
        }

        this.student = student;
        this.resourceManager = resourceManager;
        this.reservationManager = reservationManager;

        setLayout(new BorderLayout(10, 10));

        JLabel studentInfo = new JLabel(
                "Welcome, " + student.getFullName()
                + " | Student ID: " + student.getStudentId()
        );

        studentInfo.setFont(new Font("Arial", Font.BOLD, 18));
        studentInfo.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        JPanel navigationPanel =
                new JPanel(new FlowLayout(FlowLayout.CENTER));

        JButton catalogueButton = new JButton("Browse Resources");
        JButton reservationButton = new JButton("Make Reservation");
        JButton historyButton = new JButton("My Bookings");

        navigationPanel.add(catalogueButton);
        navigationPanel.add(reservationButton);
        navigationPanel.add(historyButton);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(studentInfo, BorderLayout.NORTH);
        topPanel.add(navigationPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        ResourcePanel resourcePanel =
                new ResourcePanel(resourceManager);

        ReservationPanel reservationPanel =
                new ReservationPanel(
                        reservationManager,
                        student,
                        resourceManager.getAllResources()
                );

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        contentPanel.add(resourcePanel, CATALOGUE);
        contentPanel.add(reservationPanel, RESERVATION);
        contentPanel.add(createHistoryPanel(), HISTORY);

        add(contentPanel, BorderLayout.CENTER);

        catalogueButton.addActionListener(e ->
                cardLayout.show(contentPanel, CATALOGUE)
        );

        reservationButton.addActionListener(e -> {
            reservationPanel.refreshResources(
                    resourceManager.getAllResources()
            );

            reservationPanel.setCurrentStudent(student);
            cardLayout.show(contentPanel, RESERVATION);
        });

        historyButton.addActionListener(e -> {
            refreshHistory();
            cardLayout.show(contentPanel, HISTORY);
        });
    }

    private JPanel createHistoryPanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JLabel title = new JLabel("My Reservation History");
        title.setFont(new Font("Arial", Font.BOLD, 18));

        panel.add(title, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
                new String[]{
                    "Reservation ID",
                    "Resource",
                    "Date",
                    "Start Time",
                    "End Time",
                    "Status"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        historyTable = new JTable(tableModel);
        historyTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        panel.add(new JScrollPane(historyTable), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());

        historyMessage = new JLabel(" ");

        JButton cancelButton =
                new JButton("Cancel Selected Booking");

        bottomPanel.add(historyMessage, BorderLayout.CENTER);
        bottomPanel.add(cancelButton, BorderLayout.EAST);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        cancelButton.addActionListener(
                e -> cancelSelectedReservation()
        );

        return panel;
    }

    private void refreshHistory() {

        tableModel.setRowCount(0);

        ArrayList<Reservation> reservations =
                reservationManager.getReservationsForStudent(
                        student.getStudentId()
                );

        if (reservations.isEmpty()) {
            historyMessage.setText("You have no reservations yet.");
            return;
        }

        historyMessage.setText(
                "Your reservations: " + reservations.size()
        );

        for (Reservation r : reservations) {

            Resource resource = r.getResource();

            tableModel.addRow(new Object[]{
                r.getReservationId(),
                resource != null ? resource.getName() : "Unknown",
                r.getDate(),
                r.getStartTime(),
                r.getEndTime(),
                r.getStatus()
            });
        }
    }

    private void cancelSelectedReservation() {

        int selectedRow = historyTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a reservation to cancel."
            );
            return;
        }

        String reservationId =
                tableModel.getValueAt(selectedRow, 0).toString();

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to cancel "
                        + reservationId + "?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            reservationManager.cancelReservation(reservationId);

            refreshHistory();

            JOptionPane.showMessageDialog(
                    this,
                    "Reservation cancelled successfully."
            );

        } catch (InvalidReservationException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Cancellation Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}