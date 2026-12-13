package university;

import java.io.Serializable;
import java.util.ArrayList;
import java.io.Serializable;

public class Inventory<T extends Resource> implements Serializable {

    private ArrayList<T> resources = new ArrayList<>();

    public boolean addResource(T resource) {
        for (T r : resources) {
            if (r.getId() == resource.getId()) {
                return false;
            }
        }

        resources.add(resource);
        return true;
    }

    public boolean removeResource(int id) {
        return resources.removeIf(r -> r.getId() == id);
    }

    public ArrayList<T> getAllResources() {
        return resources;
    }

    public boolean updateAvailability(int id, String availability) {
        for (T r : resources) {
            if (r.getId() == id) {
                r.setAvailability(availability);
                return true;
            }
        }
        return false;
    }

    public boolean updateQuantity(int id, int quantity) {
        for (T r : resources) {
            if (r.getId() == id) {
                r.setQuantity(quantity);
                return true;
            }
        }
        return false;
    }
}