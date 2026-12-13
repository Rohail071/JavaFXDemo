package university;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.collections.FXCollections;
import javafx.fxml.Initializable;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.util.ResourceBundle;

public class Controller implements Initializable {
    private ResourceManager manager = new ResourceManager();
    @FXML
    private TextField txtID;
    @FXML
    private TextField txtName;
    @FXML
    private ComboBox<String> cmbCategory;
    @FXML
    private ComboBox<String> cmbAvail;
    @FXML
    private TextField txtQnt;

    @FXML
    private TextField txtTempId;
    @FXML
    private TextField txtTempName;
    @FXML
    private ComboBox<String> cmbTempCategory;
    @FXML
    private ComboBox<String> cmbTempAvail;
    @FXML
    private TextField txtTempQnt;

    @FXML
    private TableView<PermanentResource> tablePermanent;
    @FXML
    private TableView<TemporaryResource> tableTemporary;

    // Permanent Columns
    @FXML
    private TableColumn<PermanentResource, Integer> colID;
    @FXML
    private TableColumn<PermanentResource, String> colName;
    @FXML
    private TableColumn<PermanentResource, String> colCat;
    @FXML
    private TableColumn<PermanentResource, String> colAvail;
    @FXML
    private TableColumn<PermanentResource, Integer> colQnt;

    // Temporary Columns
    @FXML
    private TableColumn<TemporaryResource, Integer> colTempID;
    @FXML
    private TableColumn<TemporaryResource, String> colTempName;
    @FXML
    private TableColumn<TemporaryResource, String> colTempCat;
    @FXML
    private TableColumn<TemporaryResource, String> colTempAvail;
    @FXML
    private TableColumn<TemporaryResource, Integer> colTempQnt;
    // Permanent Buttons

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnRemove;

    @FXML
    private Button btnUpdate;

    @FXML
    private Button btnClear;

    // Temporary Buttons
    @FXML
    private Button btnTempAdd;
    @FXML
    private Button btnTempRemove;
    @FXML
    private Button btnTempUpdate;
    @FXML
    private Button btnTempClear;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        // Permanent table columns
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colCat.setCellValueFactory(new PropertyValueFactory<>("category"));
        colAvail.setCellValueFactory(new PropertyValueFactory<>("availability"));
        colQnt.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        // Temporary table columns
        colTempID.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTempName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colTempCat.setCellValueFactory(new PropertyValueFactory<>("category"));
        colTempAvail.setCellValueFactory(new PropertyValueFactory<>("availability"));
        colTempQnt.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        // Load existing permanent resources
        tablePermanent.getItems().setAll(manager.getPermanentInventory().getAllResources());

        // Temporary inventory starts empty
        tableTemporary.getItems().clear();

        // ComboBox options
        cmbCategory.setItems(FXCollections.observableArrayList("Books", "Equipment", "Furniture", "Other"));

        cmbAvail.setItems(FXCollections.observableArrayList("Available", "Unavailable"));

        cmbTempCategory.setItems(FXCollections.observableArrayList("Books", "Equipment", "Furniture", "Other"));

        cmbTempAvail.setItems(FXCollections.observableArrayList("Available", "Unavailable"));
    }

    @FXML
    private void handleAddPermanent() {
        try {
            int id = Integer.parseInt(txtID.getText());
            String name = txtName.getText();
            String category = cmbCategory.getValue();
            String availability = cmbAvail.getValue();
            int quantity = Integer.parseInt(txtQnt.getText());

            PermanentResource resource = new PermanentResource(id, name, category, availability, quantity);

            if (manager.addPermanentResource(resource)) {
                tablePermanent.getItems().setAll(manager.getPermanentInventory().getAllResources());
                manager.savePermanentResources();
                clearPermanentFields();

            } else {
                System.out.println("Duplicate ID!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Enter valid ID and quantity!");
        }
    }

    @FXML
    private void handleAddTemporary() {
        try {
            int id = Integer.parseInt(txtTempId.getText());
            String name = txtTempName.getText();
            String category = cmbTempCategory.getValue();
            String availability = cmbTempAvail.getValue();
            int quantity = Integer.parseInt(txtTempQnt.getText());

            TemporaryResource resource = new TemporaryResource(id, name, category, availability, quantity);

            if (manager.addTemporaryResource(resource)) {
                tableTemporary.getItems().setAll(manager.getTemporaryInventory().getAllResources());
                clearTemporaryFields();

            } else {
                System.out.println("Duplicate ID!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Enter valid ID and quantity!");
        }
    }

    @FXML
    private void handleRemovePermanent() {
        PermanentResource selected = tablePermanent.getSelectionModel().getSelectedItem();

        if (selected != null) {
            manager.removePermanentResource(selected.getId());

            tablePermanent.getItems().setAll(manager.getPermanentInventory().getAllResources());

            manager.savePermanentResources();
        }
    }

    @FXML
    private void handleRemoveTemporary() {
        TemporaryResource selected = tableTemporary.getSelectionModel().getSelectedItem();

        if (selected != null) {
            manager.removeTemporaryResource(selected.getId());

            tableTemporary.getItems().setAll(manager.getTemporaryInventory().getAllResources());
        }
    }

    @FXML
    private void handleUpdatePermanent() {
        PermanentResource selected = tablePermanent.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                int quantity = Integer.parseInt(txtQnt.getText());
                String availability = cmbAvail.getValue();
                manager.updatePermanentAvailability(selected.getId(), availability);
                manager.updatePermanentQuantity(selected.getId(), quantity);
                tablePermanent.refresh();
                manager.savePermanentResources();
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid quantity!");
            }
        }
    }

    @FXML
    private void handleUpdateTemporary() {
        TemporaryResource selected = tableTemporary.getSelectionModel().getSelectedItem();

        if (selected != null) {
            try {
                int quantity = Integer.parseInt(txtTempQnt.getText());
                String availability = cmbTempAvail.getValue();
                manager.updateTemporaryAvailability(selected.getId(), availability);
                manager.updateTemporaryQuantity(selected.getId(), quantity);
                tableTemporary.refresh();
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid quantity!");
            }
        }
    }

    @FXML
    private void clearPermanentFields() {
        txtID.clear();
        txtName.clear();
        cmbCategory.setValue(null);
        cmbAvail.setValue(null);
        txtQnt.clear();
    }

    @FXML
    private void clearTemporaryFields() {
        txtTempId.clear();
        txtTempName.clear();
        cmbTempCategory.setValue(null);
        cmbTempAvail.setValue(null);
        txtTempQnt.clear();
    }

    public void saveData() {
        manager.savePermanentResources();
    }
}