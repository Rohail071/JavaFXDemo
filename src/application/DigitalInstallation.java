package application;
public class DigitalInstallation extends Artwork {

    private static final long serialVersionUID = 1L;

    public DigitalInstallation(String title, String artist, int quantity, String details) {
        super(title, artist, quantity, details);
    }

    @Override
    public String getType() {
        return "Digital Installation";
    }
}