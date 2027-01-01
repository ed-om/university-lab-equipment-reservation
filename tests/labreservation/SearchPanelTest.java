package labreservation;

import java.time.LocalDate;
import java.time.LocalTime;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class SearchPanelTest {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ResourceManager resourceManager = new ResourceManager();
            ReservationManager reservationManager = new ReservationManager();

            Resource lab1 = new Laboratory("L01", "Computer Lab", "Block A", 40, "Computer");
            Resource lab2 = new Laboratory("L02", "Physics Lab", "Block C", 25, "Physics");
            Resource eq1 = new Equipment("E01", "Projector", "Block B", "Display", "Good");
            resourceManager.addResource(lab1);
            resourceManager.addResource(lab2);
            resourceManager.addResource(eq1);

            try {
                Student student = new Student("U01", "Abebe Bikila", "abebe", "pass123", "STU001", "Software Eng");
                LocalDate date = LocalDate.of(2027, 2, 10);

                // PENDING booking on L01: 09:00 - 10:00
                reservationManager.createReservation(
                        student, lab1, date, LocalTime.of(9, 0), LocalTime.of(10, 0));

                // APPROVED booking on E01: 14:00 - 16:00
                Reservation r2 = reservationManager.createReservation(
                        student, eq1, date, LocalTime.of(14, 0), LocalTime.of(16, 0));
                reservationManager.updateReservationStatus(r2.getReservationId(), ReservationStatus.APPROVED);
            } catch (Exception e) {
                e.printStackTrace();
            }

            AvailabilityManager availabilityManager = new AvailabilityManager(resourceManager, reservationManager);

            JFrame frame = new JFrame("Search & Availability Test");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(950, 520);
            frame.setLocationRelativeTo(null);
            frame.add(new SearchPanel(availabilityManager));
            frame.setVisible(true);
        });
    }
}