
package resource;

import java.util.ArrayList;

public class ResourceManager {
    private ArrayList<Resource> resources;

    public ResourceManager() {
        resources = new ArrayList<>();
    }

    public boolean addResource(Resource resource) {
        if (resource == null) {
            return false;
        }

        for (Resource r : resources) {
            if (r.getResourceId().equalsIgnoreCase(resource.getResourceId())) {
                return false;
            }
        }

        resources.add(resource);
        return true;
    }

    public boolean removeResource(String resourceId) {
        for (Resource r : resources) {
            if (r.getResourceId().equalsIgnoreCase(resourceId)) {
                resources.remove(r);
                return true;
            }
        }
        return false;
    }

    public Resource findResourceById(String resourceId) {
        for (Resource r : resources) {
            if (r.getResourceId().equalsIgnoreCase(resourceId)) {
                return r;
            }
        }
        return null;
    }

    public ArrayList<Resource> searchResources(String keyword) {
        ArrayList<Resource> results = new ArrayList<>();

        if (keyword == null || keyword.trim().isEmpty()) {
            return results;
        }

        keyword = keyword.toLowerCase().trim();

        for (Resource r : resources) {
            if (r.getName().toLowerCase().contains(keyword) ||
                r.getResourceId().toLowerCase().contains(keyword) ||
                r.getResourceType().toLowerCase().contains(keyword) ||
                r.getLocation().toLowerCase().contains(keyword)) {
                results.add(r);
            }
        }

        return results;
    }

    public ArrayList<Resource> getAllResources() {
        return new ArrayList<>(resources);
    }
}
