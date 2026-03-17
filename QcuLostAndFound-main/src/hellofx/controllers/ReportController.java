package hellofx.controllers;

import hellofx.DataStore;
import hellofx.Item;
import hellofx.NotificationManager;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ReportController {

    @FXML
    private TextField itemName;

    @FXML
    private TextField foundBy;

    @FXML
    private TextField date;

    @FXML
    private TextArea description;

    @FXML
    public void submitItem() {

        Item item = new Item(
                itemName.getText(),
                foundBy.getText(),
                date.getText(),
                description.getText()
        );

        // save to DB (not just in-memory list)
        DataStore.addItem(item);
        DataStore.loadItemsFromDatabase(); // make sure the master list is refreshed

        NotificationManager.showNotification("Item submitted for approval");

        itemName.clear();
        foundBy.clear();
        date.clear();
        description.clear();
    }
}