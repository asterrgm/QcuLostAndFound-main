package hellofx.controllers;

import hellofx.DataStore;
import hellofx.Item;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class PendingController {

    @FXML
    private TableView<Item> pendingTable;

    @FXML
    private TableColumn<Item,String> itemNameColumn;

    @FXML
    private TableColumn<Item,String> foundByColumn;

    @FXML
    private TableColumn<Item,String> dateFoundColumn;

    @FXML
    private TableColumn<Item,String> descriptionColumn;

    @FXML
    public void initialize(){

        itemNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        foundByColumn.setCellValueFactory(new PropertyValueFactory<>("foundBy"));
        dateFoundColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("description"));

        FilteredList<Item> pendingItems =
                new FilteredList<>(DataStore.items, item -> !item.isApproved());

        pendingTable.setItems(pendingItems);
    }
}