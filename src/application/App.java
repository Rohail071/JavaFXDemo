package application;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.image.Image;

public class App extends Application {

    private Inventory<Artwork> inventory = new Inventory<>();
    private ObservableList<Artwork> artworkList = FXCollections.observableArrayList();
    private TableView<Artwork> table = new TableView<>();
    private TextField titleField = new TextField();
    private TextField artistField = new TextField();
    private TextField quantityField = new TextField();
    private TextField detailsField = new TextField();
    private TextField searchField = new TextField();
    private ComboBox<String> typeBox = new ComboBox<>();
    private static final String FILE_NAME = "GalleryData.dat";

    @Override
    public void start(Stage stage) {

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(15));

        Image icon = new Image(getClass().getResourceAsStream("java.png"));
        stage.getIcons().add(icon);

        Label heading = new Label("ART GALLERY MANAGEMENT");
        heading.setStyle("-fx-font-size: 24px;" + "-fx-font-weight: bold;");

        typeBox.getItems().addAll(
                "Painting",
                "Sculpture",
                "Digital Installation");

        typeBox.setValue("Painting");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(15));

        form.add(new Label("Artwork Title:"), 0, 0);
        form.add(titleField, 1, 0);

        form.add(new Label("Artist:"), 0, 1);
        form.add(artistField, 1, 1);

        form.add(new Label("Artwork Type:"), 0, 2);
        form.add(typeBox, 1, 2);

        form.add(new Label("Quantity:"), 0, 3);
        form.add(quantityField, 1, 3);

        form.add(new Label("Details:"), 0, 4);
        form.add(detailsField, 1, 4);

        Button addButton = new Button("Add Artwork");

        addButton.setOnAction(e -> addArtwork());

        searchField.setPromptText("Search by title, artist or type...");

        TableColumn<Artwork, String> titleCol = new TableColumn<>("Title");

        titleCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("title"));

        TableColumn<Artwork, String> artistCol = new TableColumn<>("Artist");

        artistCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("artist"));

        TableColumn<Artwork, String> typeCol = new TableColumn<>("Type");

        typeCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("type"));

        TableColumn<Artwork, Integer> quantityCol = new TableColumn<>("Stock");

        quantityCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("quantity"));

        TableColumn<Artwork, String> detailsCol = new TableColumn<>("Details");

        detailsCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("details"));

        table.getColumns().addAll(
                titleCol,
                artistCol,
                typeCol,
                quantityCol,
                detailsCol);

        FilteredList<Artwork> filtered = new FilteredList<>(artworkList, p -> true);
        table.setItems(filtered);
        searchField.textProperty().addListener(
                (observable, oldValue, newValue) -> {
                    String query = newValue.toLowerCase().trim();
                    filtered.setPredicate(artwork -> {
                        if (query.isEmpty()) {
                            return true;
                        }
                        return artwork.getTitle().toLowerCase().contains(query)
                                || artwork.getArtist().toLowerCase().contains(query)
                                || artwork.getType().toLowerCase().contains(query);
                    });
                });

        Button removeButton = new Button("Remove Selected");
        removeButton.setOnAction(e -> {
            Artwork selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                inventory.removeArtwork(selected);
                artworkList.remove(selected);
            } else {
                showMessage("Please select an artwork first.");
            }
        });

        Button saveButton = new Button("Save Inventory");
        saveButton.setOnAction(e -> {
            try {
                inventory.saveToFile(FILE_NAME);
                showMessage("Inventory saved successfully!");
            } catch (Exception ex) {
                showMessage("Error saving inventory: " + ex.getMessage());
            }
        });

        Button loadButton = new Button("Load Inventory");
        loadButton.setOnAction(e -> {
            try {
                inventory = Inventory.loadFromFile(FILE_NAME);
                artworkList.setAll(inventory.getArtworks());
                showMessage("Inventory loaded successfully!");
            } catch (Exception ex) {
                showMessage("Error loading inventory: " + ex.getMessage());
            }
        });

        HBox buttons = new HBox(10, addButton, removeButton, saveButton, loadButton);
        VBox top = new VBox(
                15,
                heading,
                form,
                buttons,
                new Label("Search Inventory:"),
                searchField);
        root.setTop(top);
        root.setCenter(table);
        Scene scene = new Scene(root, 950, 650);
        stage.setTitle("Art Gallery Inventory System");
        stage.setScene(scene);
        stage.show();
    }

    private void addArtwork() {
        try {
            String title = titleField.getText().trim();
            String artist = artistField.getText().trim();
            String type = typeBox.getValue();
            String details = detailsField.getText().trim();
            if (title.isEmpty() || artist.isEmpty()) {
                showMessage("Enter artwork title and artist.");
                return;
            }
            int quantity = Integer.parseInt(quantityField.getText().trim());
            if (quantity <= 0) {
                showMessage("Quantity must be greater than zero.");
                return;
            }
            Artwork artwork;
            if (type.equals("Painting")) {
                artwork = new Painting(title, artist, quantity, details);

            } else if (type.equals("Sculpture")) {
                artwork = new Sculpture(title, artist, quantity, details);
            } else {
                artwork = new DigitalInstallation(title, artist, quantity, details);
            }
            inventory.addArtwork(artwork);
            artworkList.add(artwork);

            titleField.clear();
            artistField.clear();
            quantityField.clear();
            detailsField.clear();
            showMessage("Artwork added successfully!");
        } catch (NumberFormatException ex) {
            showMessage("Please enter a valid quantity.");
        }
    }

    private void showMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Art Gallery");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    public static void main(String[] args) {
        launch(args);
    }
}