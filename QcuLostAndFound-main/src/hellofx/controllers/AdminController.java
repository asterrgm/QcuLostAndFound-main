package hellofx.controllers;

import hellofx.DataStore;
import hellofx.Item;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class AdminController {

    @FXML private TableView<Item> adminTable;
    @FXML private TableColumn<Item, String> nameCol;
    @FXML private TableColumn<Item, String> foundByCol;
    @FXML private TableColumn<Item, String> dateCol;
    @FXML private TableColumn<Item, String> descCol;

    @FXML
    public void initialize() {
        nameCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getName()));
        foundByCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getFoundBy()));
        dateCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDate()));
        descCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDescription()));

        refreshTable();
    }

    private void refreshTable() {
        DataStore.loadItemsFromDatabase();
        FilteredList<Item> pending = new FilteredList<>(DataStore.items, item -> !item.isApproved());
        adminTable.setItems(pending);
    }

    @FXML
    public void approveSelected() {
        Item selected = adminTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            DataStore.setApproved(selected.getId(), true);
            refreshTable(); // reload from DB so approved items disappear
        }
    }
}