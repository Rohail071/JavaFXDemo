package university;

import java.io.*;

public class FileHandler {

    private static final String FILE_NAME = "resources.dat";

    public static void save(Inventory<PermanentResource> inventory) {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {

            out.writeObject(inventory);
            System.out.println("Data saved!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static Inventory<PermanentResource> load() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (Inventory<PermanentResource>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new Inventory<>();
        }
    }
}