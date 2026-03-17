package hellofx;

import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;

public class Item {

    private final int id;
    private final SimpleStringProperty name;
    private final SimpleStringProperty foundBy;
    private final SimpleStringProperty date;
    private final SimpleStringProperty description;
    private final SimpleBooleanProperty approved;

    public Item(int id, String name, String foundBy, String date, String description, boolean approved) {
        this.id = id;
        this.name = new SimpleStringProperty(name);
        this.foundBy = new SimpleStringProperty(foundBy);
        this.date = new SimpleStringProperty(date);
        this.description = new SimpleStringProperty(description);
        this.approved = new SimpleBooleanProperty(approved);
    }

    public Item(String name, String foundBy, String date, String description) {
        this(0, name, foundBy, date, description, false);
    }

    public String getName() {
        return name.get();
    }

    public String getFoundBy() {
        return foundBy.get();
    }

    public String getDate() {
        return date.get();
    }

    public String getDescription() {
        return description.get();
    }

    public boolean isApproved() {
        return approved.get();
    }

    public int getId() {
        return id;
    }

    /**
     * Returns the status string used in the database.
     *
     * @return "Approved" when approved; otherwise "Pending".
     */
    public String getStatus() {
        return isApproved() ? "Approved" : "Pending";
    }

    public void approve() {
        approved.set(true);
    }
}