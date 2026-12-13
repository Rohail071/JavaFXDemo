package application;
import java.io.Serializable;

public abstract class Artwork implements Serializable {

    private static final long serialVersionUID = 1L;

    private String title;
    private String artist;
    private int quantity;
    private String details;

    public Artwork(String title, String artist, int quantity, String details) {
        this.title = title;
        this.artist = artist;
        this.quantity = quantity;
        this.details = details;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getDetails() {
        return details;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public abstract String getType();
}