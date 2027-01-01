package labreservation;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class AvailabilityManagerTest {

    public static void main(String[] args) {
        ResourceManager resourceManager = new ResourceManager();
        ReservationManager reservationManager = new ReservationManager();
        AvailabilityManager availabilityManager = new AvailabilityManager(resourceManager, reservationManager);

        // Setup sample resources
        Resource lab1 = new Laboratory("L01", "Computer Lab", "Block A", 40, "Computer");
        Resource lab2 = new Laboratory("L02", "Physics Lab", "Block C", 25, "Physics");
        Resource eq1 = new Equipment("E01", "Projector", "Block B", "Display", "Good");
        resourceManager.addResource(lab1);
        resourceManager.addResource(lab2);
        resourceManager.addResource(eq1);

        // Setup sample student & bookings
        Student student = new Student("U01", "Abebe Bikila", "abebe", "pass123", "STU001", "Software Eng");
        LocalDate testDate = LocalDate.of(2027, 2, 10);

        try {
            // PENDING booking on L01: 09:00 - 10:00
            reservationManager.createReservation(
                    student, lab1, testDate, LocalTime.of(9, 0), LocalTime.of(10, 0));

            // APPROVED booking on E01: 14:00 - 16:00
            Reservation approvedRes = reservationManager.createReservation(
                    student, eq1, testDate, LocalTime.of(14, 0), LocalTime.of(16, 0));
            reservationManager.updateReservationStatus(approvedRes.getReservationId(), ReservationStatus.APPROVED);

            // CANCELLED booking on L02: 11:00 - 12:00 (should NOT block availability)
            Reservation cancelledRes = reservationManager.createReservation(
                    student, lab2, testDate, LocalTime.of(11, 0), LocalTime.of(12, 0));
            reservationManager.cancelReservation(cancelledRes.getReservationId());

            // 1. Search by resource name or keyword
            ArrayList<Resource> labResults = availabilityManager.searchResources("Computer");
            assertCheck("1. Search by keyword 'Computer' returns 1 result", labResults.size() == 1);

            ArrayList<Resource> allResults = availabilityManager.searchResources("");
            assertCheck("1b. Empty search returns all 3 resources", allResults.size() == 3);

            // 2. Search with no matching result
            ArrayList<Resource> emptyResults = availabilityManager.searchResources("Chemistry");
            assertCheck("2. Search with no match returns 0 results without crashing", emptyResults.isEmpty());

            // 3. Check resource with no overlapping booking
            boolean l02Free = availabilityManager.isResourceAvailable(
                    "L02", testDate, LocalTime.of(9, 0), LocalTime.of(10, 0));
            assertCheck("3. Resource with no overlapping booking is available", l02Free);

            boolean l02AfterCancel = availabilityManager.isResourceAvailable(
                    "L02", testDate, LocalTime.of(11, 0), LocalTime.of(12, 0));
            assertCheck("3b. Resource with CANCELLED booking is available", l02AfterCancel);

            // 4. Check resource with overlapping PENDING or APPROVED booking
            boolean l01PendingConflict = availabilityManager.isResourceAvailable(
                    "L01", testDate, LocalTime.of(9, 30), LocalTime.of(10, 30));
            assertCheck("4a. Overlapping PENDING booking reports unavailable", !l01PendingConflict);

            boolean e01ApprovedConflict = availabilityManager.isResourceAvailable(
                    "E01", testDate, LocalTime.of(15, 0), LocalTime.of(17, 0));
            assertCheck("4b. Overlapping APPROVED booking reports unavailable", !e01ApprovedConflict);

            // 5. Check slot starting exactly when another booking ends (back-to-back)
            boolean l01BackToBack = availabilityManager.isResourceAvailable(
                    "L01", testDate, LocalTime.of(10, 0), LocalTime.of(11, 0));
            assertCheck("5. Back-to-back slot (10:00-11:00 after 09:00-10:00) is available", l01BackToBack);

            // 5b. Filter search results by availability (at 09:30-10:30, L01 is busy so only L02 and E01 are free)
            ArrayList<Resource> freeAtNineThirty = availabilityManager.searchAvailableResources(
                    "", "All", "", testDate, LocalTime.of(9, 30), LocalTime.of(10, 30));
            assertCheck("5b. Availability filter excludes booked L01 and keeps 2 free resources",
                    freeAtNineThirty.size() == 2);

            // 6. Missing / invalid date or time throws InvalidReservationException cleanly
            boolean invalidHandled = false;
            try {
                availabilityManager.isResourceAvailable(
                        "L01", testDate, LocalTime.of(12, 0), LocalTime.of(10, 0));
            } catch (InvalidReservationException expected) {
                invalidHandled = true;
            }
            assertCheck("6a. Invalid time range (end before start) throws InvalidReservationException", invalidHandled);

            boolean nullDateHandled = false;
            try {
                availabilityManager.isResourceAvailable(
                        "L01", null, LocalTime.of(10, 0), LocalTime.of(11, 0));
            } catch (InvalidReservationException expected) {
                nullDateHandled = true;
            }
            assertCheck("6b. Null date throws InvalidReservationException", nullDateHandled);

            System.out.println("\nAll AvailabilityManager tests finished!");

        } catch (Exception e) {
            System.err.println("Unexpected test failure: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void assertCheck(String label, boolean condition) {
        System.out.println((condition ? "[PASS] " : "[FAIL] ") + label);
    }
}