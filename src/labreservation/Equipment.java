
package labreservation;

public class Equipment extends Resource {
    private String equipmentType;
    private String condition;

    public Equipment(String resourceId, String name, String location, String equipmentType, String condition) {
        super(resourceId, name, location);
        this.equipmentType = equipmentType;
        this.condition = condition;
    }

    public String getEquipmentType() {
        return equipmentType;
    }

    public String getCondition() {
        return condition;
    }

    @Override
    public String getResourceType() {
        return "Equipment";
    }

    @Override
    public String getDetails() {
        return "ID: " + getResourceId() +
               ", Name: " + getName() +
               ", Location: " + getLocation() +
               ", Equipment Type: " + equipmentType +
               ", Condition: " + condition;
    }
}
