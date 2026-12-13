package university;

public class ResourceManager {
    private Inventory<PermanentResource> permanentInventory;
    private Inventory<TemporaryResource> temporaryInventory;

    public ResourceManager() {
        permanentInventory = FileHandler.load();
        temporaryInventory = new Inventory<>();
    }

    public boolean addPermanentResource(PermanentResource resource) {
        return permanentInventory.addResource(resource);
    }

    public void savePermanentResources() {
        FileHandler.save(permanentInventory);
    }

    public boolean addTemporaryResource(TemporaryResource resource) {
        return temporaryInventory.addResource(resource);
    }

    public boolean removePermanentResource(int id) {
        return permanentInventory.removeResource(id);
    }

    public boolean removeTemporaryResource(int id) {
        return temporaryInventory.removeResource(id);
    }

    public boolean updatePermanentAvailability(int id, String availability) {
        return permanentInventory.updateAvailability(id, availability);
    }

    public boolean updatePermanentQuantity(int id, int quantity) {
        return permanentInventory.updateQuantity(id, quantity);
    }

    public boolean updateTemporaryAvailability(int id, String availability) {
        return temporaryInventory.updateAvailability(id, availability);
    }

    public boolean updateTemporaryQuantity(int id, int quantity) {
        return temporaryInventory.updateQuantity(id, quantity);
    }

    public Inventory<PermanentResource> getPermanentInventory() {
        return permanentInventory;
    }

    public Inventory<TemporaryResource> getTemporaryInventory() {
        return temporaryInventory;
    }
}