package labreservation;

import java.util.ArrayList;

public class ResourceManager {

    private ArrayList<Resource> resources;

    public ResourceManager() {
        resources = new ArrayList<>();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public boolean addResource(Resource resource) {

        if (resource == null ||
            isBlank(resource.getResourceId()) ||
            isBlank(resource.getName()) ||
            isBlank(resource.getLocation())) {
            return false;
        }

        String newId = resource.getResourceId().trim();

        for (Resource existing : resources) {
            if (existing.getResourceId().trim().equalsIgnoreCase(newId)) {
                return false;
            }
        }

        resources.add(resource);
        return true;
    }

    public boolean removeResource(String resourceId) {

        if (isBlank(resourceId)) {
            return false;
        }

        String id = resourceId.trim();

        for (int i = 0; i < resources.size(); i++) {
            Resource resource = resources.get(i);

            if (resource.getResourceId().trim().equalsIgnoreCase(id)) {
                resources.remove(i);
                return true;
            }
        }

        return false;
    }

    public Resource findResourceById(String resourceId) {

        if (isBlank(resourceId)) {
            return null;
        }

        String id = resourceId.trim();

        for (Resource resource : resources) {
            if (resource.getResourceId().trim().equalsIgnoreCase(id)) {
                return resource;
            }
        }

        return null;
    }

    public ArrayList<Resource> searchResources(String keyword) {
        return searchResources(keyword, null, null);
    }

    public ArrayList<Resource> searchResources(
        String keyword,
        String type,
        String location
    ) {

        ArrayList<Resource> results = new ArrayList<>();

        if (isBlank(keyword) && isBlank(type) && isBlank(location)) {
            return results;
        }

        String key = keyword == null ? "" : keyword.trim();
        String resourceType = type == null ? "" : type.trim();
        String resourceLocation = location == null ? "" : location.trim();

        for (Resource resource : resources) {

            boolean keywordMatches =
                key.isEmpty() ||
                containsIgnoreCase(resource.getName(), key) ||
                containsIgnoreCase(resource.getResourceId(), key) ||
                containsIgnoreCase(resource.getResourceType(), key) ||
                containsIgnoreCase(resource.getLocation(), key);

            boolean typeMatches =
                resourceType.isEmpty() ||
                containsIgnoreCase(resource.getResourceType(), resourceType);

            boolean locationMatches =
                resourceLocation.isEmpty() ||
                containsIgnoreCase(resource.getLocation(), resourceLocation);

            if (keywordMatches && typeMatches && locationMatches) {
                results.add(resource);
            }
        }

        return results;
    }

    private boolean containsIgnoreCase(String value, String search) {
        return value != null &&
               value.toLowerCase().contains(search.toLowerCase());
    }

    public ArrayList<Resource> getAllResources() {
        return new ArrayList<>(resources);
    }
}
