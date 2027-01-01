package labreservation;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

/**
 * Coordinates ResourceManager and ReservationManager to search resources,
 * filter search results by date/time availability, and check slot availability.
 *
 * Author: Fikirte
 */
public class AvailabilityManager {

    private final ResourceManager resourceManager;
    private final ReservationManager reservationManager;

    public AvailabilityManager(ResourceManager resourceManager, ReservationManager reservationManager) {
        if (resourceManager == null || reservationManager == null) {
            throw new IllegalArgumentException("ResourceManager and ReservationManager cannot be null.");
        }
        this.resourceManager = resourceManager;
        this.reservationManager = reservationManager;
    }

    /**
     * Searches resources using ResourceManager.
     * If keyword, type, and location are all empty, returns all resources via getAllResources().
     */
    public ArrayList<Resource> searchResources(String keyword, String type, String location) {
        String cleanKeyword = (keyword == null) ? "" : keyword.trim();
        String cleanType = (type == null || "All".equalsIgnoreCase(type.trim())) ? "" : type.trim();
        String cleanLocation = (location == null) ? "" : location.trim();

        if (cleanKeyword.isEmpty() && cleanType.isEmpty() && cleanLocation.isEmpty()) {
            return resourceManager.getAllResources();
        }

        return resourceManager.searchResources(cleanKeyword, cleanType, cleanLocation);
    }

    /**
     * Convenience overload for keyword-only searches.
     */
    public ArrayList<Resource> searchResources(String keyword) {
        return searchResources(keyword, null, null);
    }

    /**
     * Checks whether a resource (by ID) is available for the requested date and time slot.
     * Reuses ReservationManager.hasTimeConflict(...) without duplicating conflict logic.
     */
    public boolean isResourceAvailable(String resourceId, LocalDate date, LocalTime startTime, LocalTime endTime)
            throws InvalidReservationException {

        if (resourceId == null || resourceId.trim().isEmpty()) {
            throw new InvalidReservationException("Resource ID is required.");
        }

        Resource resource = resourceManager.findResourceById(resourceId.trim());
        if (resource == null) {
            throw new InvalidReservationException("Resource not found: " + resourceId.trim());
        }

        return isResourceAvailable(resource, date, startTime, endTime);
    }

    /**
     * Checks whether a Resource object is available for the requested date and time slot.
     * Reuses ReservationManager.hasTimeConflict(...).
     */
    public boolean isResourceAvailable(Resource resource, LocalDate date, LocalTime startTime, LocalTime endTime)
            throws InvalidReservationException {

        if (resource == null) {
            throw new InvalidReservationException("Resource cannot be null.");
        }
        validateDateAndTime(date, startTime, endTime);

        return !reservationManager.hasTimeConflict(resource, date, startTime, endTime);
    }

    /**
     * Searches resources and filters the results to only those available
     * for the selected date and time range.
     */
    public ArrayList<Resource> searchAvailableResources(
            String keyword,
            String type,
            String location,
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime) throws InvalidReservationException {

        validateDateAndTime(date, startTime, endTime);

        ArrayList<Resource> matchingResources = searchResources(keyword, type, location);
        ArrayList<Resource> availableResources = new ArrayList<>();

        for (Resource resource : matchingResources) {
            if (isResourceAvailable(resource, date, startTime, endTime)) {
                availableResources.add(resource);
            }
        }

        return availableResources;
    }

    /**
     * Validates that date, startTime, and endTime are provided and startTime < endTime.
     */
    public void validateDateAndTime(LocalDate date, LocalTime startTime, LocalTime endTime)
            throws InvalidReservationException {

        if (date == null || startTime == null || endTime == null) {
            throw new InvalidReservationException("Date, start time, and end time are all required.");
        }
        if (!startTime.isBefore(endTime)) {
            throw new InvalidReservationException("Start time must be before end time.");
        }
    }
}