package hellofx.controllers;

import hellofx.DataStore;
import hellofx.Item;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class ViewController {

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

    @FXML
    public void initialize() {
        itemNameColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getName()));
        foundByColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getFoundBy()));
        dateFoundColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDate()));
        descriptionColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDescription()));

        FilteredList<Item> approvedItems = new FilteredList<>(DataStore.items, Item::isApproved);
        approvedTable.setItems(approvedItems);
    }
}