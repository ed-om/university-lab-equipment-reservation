
# University Lab & Equipment Reservation System

A Java Object-Oriented Programming group project focused on developing an applet-based system for managing university laboratory and equipment reservations.

## Project Overview

The University Lab & Equipment Reservation System is designed to simplify how university students access and reserve laboratories and equipment.

Students can log in, browse available resources, check availability, and submit reservation requests for specific dates and times.

Administrators can manage laboratories and equipment, review reservation requests, and approve or reject bookings.

The system also detects overlapping reservations to prevent multiple users from booking the same resource at conflicting times.

## Main Features

- Student and administrator authentication.
- Role-based access control.
- Laboratory and equipment management.
- Resource catalogue and search functionality.
- Resource availability checking.
- Reservation creation and cancellation.
- Date and time validation.
- Automatic reservation conflict detection.
- Reservation history and status tracking.
- Administrator reservation approval and rejection.
- Graphical user interface implemented through a Java Applet.

## Java Concepts

The project demonstrates the following concepts covered in our Object-Oriented Programming course:

- **Classes and Objects:** Creating classes and objects to represent users, resources, laboratories, equipment, and reservations.
- **Encapsulation:** Protecting object attributes using private fields and public getters and setters.
- **Inheritance:** Creating specialized classes from common parent classes.
- **Polymorphism:** Implementing method overriding and dynamic method dispatch.
- **Abstraction:** Using abstract classes and methods to define common behaviors.
- **Exception Handling:** Handling invalid inputs, unavailable resources, and reservation conflicts using try-catch and custom exceptions.
- **GUI:** Building the interface using Java Applet with AWT/Swing components.
- **Event Handling:** Responding to button clicks, form submissions, and other user interactions.
- **Collections:** Managing users, resources, and reservations using ArrayList.

## Technologies

- Java
- Java AWT and Swing
- Java Applet
- ArrayList
- Java Exception Handling
- Git and GitHub

## Project Structure

```text
university-lab-equipment-reservation/
│
├── src/
│   └── labreservation/
│       │
│       ├── User.java
│       ├── Student.java
│       ├── Admin.java
│       ├── AuthManager.java
│       ├── InvalidLoginException.java
│       ├── LoginPanel.java
│       │
│       ├── Resource.java
│       ├── Laboratory.java
│       ├── Equipment.java
│       ├── ResourceManager.java
│       ├── ResourcePanel.java
│       │
│       ├── Reservation.java
│       ├── ReservationManager.java
│       ├── ReservationStatus.java
│       ├── BookingConflictException.java
│       ├── InvalidReservationException.java
│       ├── ReservationPanel.java
│       │
│       ├── AdminManager.java
│       ├── AdminPanel.java
│       ├── AdminDashboardPanel.java
│       │
│       ├── StudentDashboardPanel.java
│       ├── ReservationHistoryPanel.java
│       │
│       ├── AvailabilityManager.java
│       ├── SearchPanel.java
│       │
│       └── LabReservationApplet.java
│
├── README.md
└── .gitignore
```

*The structure may be expanded if additional supporting classes are needed.*

## Team Responsibilities

Every member is responsible for implementing and testing an assigned module.

| Member | Assigned Work | Main Responsibilities |
|---|---|---|
| Edlawit | User Accounts & Authentication | User hierarchy, registration, login, and role identification |
| Eleham | Laboratory & Equipment Catalogue | Resource classes, resource management, and catalogue interface |
| Finot | Reservation Management | Booking, cancellation, validation, and conflict detection |
| Nardos | Administrator Management | Admin dashboard, reservation approval/rejection, and system summaries |
| Efrata | Student Dashboard & History | Student dashboard, reservation history, and status filtering |
| Fikirte | Search & Availability | Resource searching, filtering, and availability checking |
| Edom | Applet Entry Point & Integration | Applet entry class, module integration, PR reviews, and final verification |

## GitHub Branch Strategy

Each member works on a dedicated feature branch.

### Branches

| Branch | Assigned Member |
|---|---|
| `main` | Edom - Project maintainer |
| `feature/user-authentication` | Edlawit |
| `feature/resource-catalogue` | Eleham |
| `feature/reservation-management` | Finot |
| `feature/admin-management` | Nardos |
| `feature/student-dashboard` | Efrata |
| `feature/availability-search` | Fikirte |
| `feature/applet-integration` | Edom |

### GitHub Rules

- Do not push directly to `main`.
- Work only on your assigned feature branch.
- Do not overwrite another member's implementation.
- Use meaningful commit messages.
- Do not change shared class names or method signatures without discussing them with the group.
- Every module must be tested before its Pull Request is submitted.
- Pull Requests must include a description of the implementation and testing performed.
- Edom is responsible for reviewing and managing the other six members' Pull Requests.
- Every member remains responsible for fixing issues in their own assigned module.

## Applet Compatibility

This project specifically requires a Java Applet, not a standalone desktop application.

The final project must have `LabReservationApplet.java` as its entry class, extending `java.applet.Applet`.

Applet technology is obsolete. The Applet API was removed in JDK 26, and appletviewer was removed in JDK 11. An instructor-approved legacy Java environment must therefore be confirmed before development.

References:
- [Oracle JDK 26 - Removed APIs](https://docs.oracle.com/en/java/javase/26/migrate/removed-apis.html)
- [Oracle Java SE 8 Documentation](https://docs.oracle.com/javase/8/docs/)

## Project Goal

The goal is to develop a functional university laboratory and equipment reservation system while demonstrating the practical application of Java OOP concepts through a collaborative, modular implementation.

---

**Academic Group Project | Java Object-Oriented Programming**
