
package labreservation;

public abstract class Resource {
    private String resourceId;
    private String name;
    private String location;

    public Resource(String resourceId, String name, String location) {
        this.resourceId = resourceId;
        this.name = name;
        this.location = location;
    }

    public String getResourceId() {
        return resourceId;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public abstract String getResourceType();

    public abstract String getDetails();
}
