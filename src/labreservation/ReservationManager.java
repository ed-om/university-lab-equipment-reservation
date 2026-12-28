package labreservation;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class ReservationManager {
    private ArrayList<Reservation> reservations;
    private int nextId;

    public ReservationManager() {
        this.reservations = new ArrayList<>();
        this.nextId = 1;
    }

    public Reservation createReservation(Student student, Resource resource, LocalDate date, LocalTime start, LocalTime end)
            throws InvalidReservationException, BookingConflictException {

        if (student == null) {
            throw new InvalidReservationException("Student cannot be null.");
        }
        if (resource == null) {
            throw new InvalidReservationException("Resource cannot be null.");
        }
        if (date == null || start == null || end == null) {
            throw new InvalidReservationException("Date, start time, and end time are required.");
        }
        if (!start.isBefore(end)) {
            throw new InvalidReservationException("Start time must be before end time.");
        }
        if (hasTimeConflict(resource, date, start, end)) {
            throw new BookingConflictException(
                "Time conflict detected for " + resource.getName() + " on " + date
                + " between " + start + " and " + end + "."
            );
        }

        String reservationId = "RES-" + String.format("%03d", nextId++);
        Reservation reservation = new Reservation(reservationId, student, resource, date, start, end);
        reservations.add(reservation);
        return reservation;
    }

    public boolean hasTimeConflict(Resource resource, LocalDate date,
                                   LocalTime start, LocalTime end) {
        if (resource == null || date == null || start == null || end == null) {
            return false;
        }

        for (Reservation existing : reservations) {
            ReservationStatus existingStatus = existing.getStatus();
            if (existingStatus != ReservationStatus.PENDING
                    && existingStatus != ReservationStatus.APPROVED) {
                continue;
            }

            boolean sameResource = existing.getResource().getResourceId()
                    .equals(resource.getResourceId());
            boolean sameDate = existing.getDate().equals(date);

            if (sameResource && sameDate) {
                
                boolean overlaps = start.isBefore(existing.getEndTime())
                        && end.isAfter(existing.getStartTime());
                if (overlaps) {
                    return true;
                }
            }
        }
        return false;
    }

    public ArrayList<Reservation> getAllReservations() {
        return new ArrayList<>(reservations);
    }

    public ArrayList<Reservation> getReservationsForStudent(String studentId) {
        ArrayList<Reservation> result = new ArrayList<>();
        if (studentId == null || studentId.trim().isEmpty()) {
            return result;
        }

        for (Reservation r : reservations) {
            if (r.getStudent() != null && studentId.equals(r.getStudent().getStudentId())) {
                result.add(r);
            }
        }
        return result;
    }

    public void cancelReservation(String id) throws InvalidReservationException {
        Reservation reservation = findById(id);
        if (reservation == null) {
            throw new InvalidReservationException("Reservation not found: " + id);
        }

        if (reservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new InvalidReservationException("Reservation is already cancelled.");
        }
        if (reservation.getStatus() == ReservationStatus.REJECTED) {
            throw new InvalidReservationException("Rejected reservations cannot be cancelled.");
        }

        reservation.setStatus(ReservationStatus.CANCELLED);
    }

    public void updateReservationStatus(String id, ReservationStatus status)
            throws InvalidReservationException {
        Reservation reservation = findById(id);
        if (reservation == null) {
            throw new InvalidReservationException("Reservation not found: " + id);
        }
        if (status != ReservationStatus.APPROVED && status != ReservationStatus.REJECTED) {
            throw new InvalidReservationException("Admin status update must be APPROVED or REJECTED.");
        }
        if (reservation.getStatus() != ReservationStatus.PENDING) {
            throw new InvalidReservationException(
                "Only PENDING reservations can be updated. Current status: " + reservation.getStatus()
            );
        }

        reservation.setStatus(status);
    }

    private Reservation findById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        for (Reservation r : reservations) {
            if (id.equals(r.getReservationId())) {
                return r;
            }
        }
        return null;
    }
}