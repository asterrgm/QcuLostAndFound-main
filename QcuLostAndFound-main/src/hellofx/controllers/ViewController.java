package hellofx.controllers;

import hellofx.DataStore;
import hellofx.Item;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class ViewController {

    @FXML
    private AnchorPane root;            // make sure your FXML root has fx:id="root"

    @FXML
    private TableView<Item> approvedTable;

    @FXML
    private TableColumn<Item, String> itemNameColumn;

    @FXML
    private TableColumn<Item, String> foundByColumn;

    @FXML
    private TableColumn<Item, String> dateFoundColumn;

    @FXML
    private TableColumn<Item, String> descriptionColumn;

    private final StringBuilder secretCode = new StringBuilder();
    private static final String ADMIN_CODE = "ADMIN"; // whatever you want

    @FXML
    public void initialize() {
        itemNameColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getName()));
        foundByColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getFoundBy()));
        dateFoundColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDate()));
        descriptionColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDescription()));

        DataStore.loadItemsFromDatabase();
        FilteredList<Item> approvedItems = new FilteredList<>(DataStore.items, Item::isApproved);
        approvedTable.setItems(approvedItems);

        // Delay attaching key listener until scene is ready
        Platform.runLater(() -> root.getScene().addEventFilter(KeyEvent.KEY_PRESSED, this::onKeyPressed));
    }

    private void onKeyPressed(KeyEvent event) {
        // Example: ctrl+shift+A opens admin panel
        if (event.isControlDown() && event.isShiftDown() && event.getCode() == KeyCode.A) {
            openAdminWindow();
            return;
        }

        // Or type a secret word (e.g. "ADMIN")
        if (!event.getText().isEmpty()) {
            secretCode.append(event.getText().toUpperCase());
            if (secretCode.toString().endsWith(ADMIN_CODE)) {
                openAdminWindow();
                secretCode.setLength(0);
            }
            if (secretCode.length() > 20) { // prevent it growing forever
                secretCode.delete(0, secretCode.length() - 10);
            }
        }
    }

    private void openAdminWindow() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/hellofx/views/AdminView.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Admin Panel");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}