package application;
public class Painting extends Artwork {

    private static final long serialVersionUID = 1L;

    public Painting(String title, String artist, int quantity, String details) {
        super(title, artist, quantity, details);
    }

    @Override
    public String getType() {
        return "Painting";
    }
}