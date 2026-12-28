package labreservation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class ReservationPanel extends JPanel {
    private ReservationManager reservationManager;
    private Student currentStudent;
    private ArrayList<Resource> availableResources;

    private JComboBox<Resource> resourceComboBox;
    private JTextField dateField;
    private JTextField startTimeField;
    private JTextField endTimeField;
    private JButton submitButton;
    private JLabel messageLabel;

    public ReservationPanel(ReservationManager reservationManager,
                            Student currentStudent,
                            ArrayList<Resource> availableResources) {
        this.reservationManager = reservationManager;
        this.currentStudent = currentStudent;
        this.availableResources = (availableResources != null)
                ? availableResources : new ArrayList<>();

        initComponents();
    }

    private void initComponents() {
        setLayout(new GridLayout(6, 2, 8, 8));

        add(new JLabel("Select Resource:"));
        resourceComboBox = new JComboBox<>();
        refreshResources(availableResources);
        add(resourceComboBox);

        add(new JLabel("Date (YYYY-MM-DD):"));
        dateField = new JTextField();
        add(dateField);

        add(new JLabel("Start Time (HH:MM):"));
        startTimeField = new JTextField();
        add(startTimeField);

        add(new JLabel("End Time (HH:MM):"));
        endTimeField = new JTextField();
        add(endTimeField);

        submitButton = new JButton("Submit Reservation");
        add(submitButton);

        messageLabel = new JLabel(" ");
        add(messageLabel);

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleSubmit();
            }
        });
    }

    public void refreshResources(ArrayList<Resource> resources) {
        resourceComboBox.removeAllItems();
        if (resources != null) {
            for (Resource r : resources) {
                resourceComboBox.addItem(r);
            }
        }
    }

    public void setCurrentStudent(Student student) {
        this.currentStudent = student;
    }

    private void handleSubmit() {
        try {
            Resource selectedResource = (Resource) resourceComboBox.getSelectedItem();
            LocalDate date = LocalDate.parse(dateField.getText().trim());
            LocalTime start = LocalTime.parse(startTimeField.getText().trim());
            LocalTime end = LocalTime.parse(endTimeField.getText().trim());

            Reservation created = reservationManager.createReservation(
                    currentStudent, selectedResource, date, start, end
            );
            messageLabel.setText("Success! Created " + created.getReservationId()
                    + " (" + created.getStatus() + ")");
        } catch (DateTimeParseException ex) {
            messageLabel.setText("Invalid format. Use YYYY-MM-DD and HH:MM.");
        } catch (InvalidReservationException | BookingConflictException ex) {
            messageLabel.setText("Error: " + ex.getMessage());
        }
    }
}