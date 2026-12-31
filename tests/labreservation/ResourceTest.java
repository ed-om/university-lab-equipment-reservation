package labreservation;

public class ResourceTest {
    public static void main(String[] args) {
        ResourceManager manager = new ResourceManager();

        Resource lab = new Laboratory("L01", "Computer Lab", "Block A", 40, "Computer");
        Resource equipment = new Equipment("E01", "Projector", "Block B", "Display", "Good");

        System.out.println("Add Lab: " + manager.addResource(lab));
        System.out.println("Add Equipment: " + manager.addResource(equipment));

        System.out.println("Add Duplicate: " + manager.addResource(lab));

        System.out.println("\nAll Resources:");
        for (Resource r : manager.getAllResources()) {
            System.out.println(r.getDetails());
        }

        System.out.println("\nSearch Computer:");
        for (Resource r : manager.searchResources("Computer")) {
            System.out.println(r.getDetails());
        }

        System.out.println("\nFind E01: " + manager.findResourceById("E01").getName());

        System.out.println("\nRemove E01: " + manager.removeResource("E01"));
        System.out.println("Find E01 after removal: " + manager.findResourceById("E01"));
    }
}