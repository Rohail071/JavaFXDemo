package application;

import java.io.*;
import java.util.*;

public class Inventory<T extends Artwork> implements Serializable {
    private static final long serialVersionUID = 1L;

    private ArrayList<T> artworks = new ArrayList<>();

    public void addArtwork(T artwork) {
        artworks.add(artwork);
    }

    public void removeArtwork(T artwork) {
        artworks.remove(artwork);
    }

    public ArrayList<T> getArtworks() {
        return artworks;
    }

    public ArrayList<T> search(String query) {

        ArrayList<T> results = new ArrayList<>();

        for (T artwork : artworks) {

            if (artwork.getTitle().toLowerCase().contains(query.toLowerCase())
            || artwork.getArtist().toLowerCase().contains(query.toLowerCase())
            || artwork.getType().toLowerCase().contains(query.toLowerCase())) {
                results.add(artwork);
            }
        }

        return results;
    }

    public void saveToFile(String filename) throws IOException {
        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename));

        out.writeObject(this);
        out.close();
    }

    
    @SuppressWarnings("unchecked")
    public static Inventory<Artwork> loadFromFile(String filename) throws IOException, ClassNotFoundException {

        ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename));

        Inventory<Artwork> loaded = (Inventory<Artwork>) in.readObject();

        in.close();

        return loaded;
    }
}