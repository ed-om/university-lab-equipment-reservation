
package labreservation;

public class Laboratory extends Resource {
    private int capacity;
    private String labType;

    public Laboratory(String resourceId, String name, String location, int capacity, String labType) {
        super(resourceId, name, location);
        this.capacity = capacity;
        this.labType = labType;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getLabType() {
        return labType;
    }

    @Override
    public String getResourceType() {
        return "Laboratory";
    }

    @Override
    public String getDetails() {
        return "ID: " + getResourceId() +
               ", Name: " + getName() +
               ", Location: " + getLocation() +
               ", Capacity: " + capacity +
               ", Lab Type: " + labType;
    }
}
