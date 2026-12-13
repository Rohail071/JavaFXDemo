package university;

import java.io.Serializable;

public class PermanentResource extends Resource {
    public PermanentResource(int id, String name, String category, String availability, int quantity) {
        super(id, name, category, availability, quantity);
    }
}