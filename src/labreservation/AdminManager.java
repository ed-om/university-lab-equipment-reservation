package labreservation;

import java.util.ArrayList;

public class AdminManager {
    private ReservationManager reservationManager;
    private ResourceManager resourceManager;
    private AuthManager authManager;

public AdminManager(ReservationManager reservationManager,
                    ResourceManager resourceManager,
                    AuthManager authManager) {
    this.reservationManager = reservationManager;
    this.resourceManager = resourceManager;
    this.authManager = authManager;
}
public ArrayList<Reservation> getPendingReservations() {
    ArrayList<Reservation> pending = new ArrayList<Reservation>();
    for (Reservation r : reservationManager.getAllReservations()) {
        if (r.getStatus() == ReservationStatus.PENDING) {
            pending.add(r);
        }
    }
    return pending;
}
public void approveReservation(String id)
        throws InvalidReservationException {
    reservationManager.updateReservationStatus(id, ReservationStatus.APPROVED);
}
public void rejectReservation(String id)
        throws InvalidReservationException {
    reservationManager.updateReservationStatus(id, ReservationStatus.REJECTED);
}
public String getSystemSummary() {
    int students = 0;
for (User u : authManager.getAllUsers()){
    if(u.getRole().equals( "STUDENT")){
        students += 1;
    }
}

    return "Resources: " + resourceManager.getAllResources().size()
    + ", Reservations: " + reservationManager.getAllReservations().size()
    + ", Pending: " + getPendingReservations().size()
    + ", Students: " + students;
}
public boolean isAdmin(User user) {
    return user != null && user.getRole().equals("ADMIN");
}
}
