package labreservation;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reservation {
    private String reservationId;
    private Student student;
    private Resource resource;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private ReservationStatus status;

    public Reservation(String reservationId, Student student, Resource resource,   LocalDate date, LocalTime startTime, LocalTime endTime) {
        this.reservationId = reservationId;
        this.student = student;
        this.resource = resource;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = ReservationStatus.PENDING;
    }

    public String getReservationId() {
        return reservationId;
    }

    public Student getStudent() {
        return student;
    }

    public Resource getResource() {
        return resource;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public ReservationStatus getStatus() {
        return status;
    }
    void setStatus(ReservationStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return reservationId + " | " + resource.getName() + " | "
                + date + " " + startTime + "-" + endTime + " | " + status;
    }
}