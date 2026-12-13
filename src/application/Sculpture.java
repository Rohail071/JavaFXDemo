package application;
public class Sculpture extends Artwork {

    private static final long serialVersionUID = 1L;

    public Sculpture(String title, String artist, int quantity, String details) {
        super(title, artist, quantity, details);
    }

    @Override
    public String getType() {
        return "Sculpture";
    }
}