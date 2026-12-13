package university;

import java.io.Serializable;

public class Resource implements Serializable {
    protected int id;
    protected String name;
    protected String category;
    protected String availability;
    protected int quantity;

    public Resource(int id, String name, String category, String availability, int quantity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.availability = availability;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getAvailability() {
        return availability;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}