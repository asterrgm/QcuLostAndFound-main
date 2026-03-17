package hellofx;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class DataStore {

    public static final ObservableList<Item> items = FXCollections.observableArrayList();

    private static final String URL = "jdbc:mysql://localhost:3306/lostfound_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = ""; // your XAMPP MySQL password

    // Status values stored in the DB
    public static final String STATUS_APPROVED = "Approved";
    public static final String STATUS_PENDING = "Pending";

    private static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }

    /**
     * Loads all items from the database and updates the shared observable list.
     */
    public static void loadItemsFromDatabase() {
        items.clear();

        String sql = "SELECT id, item_name, found_by, date_found, description, status FROM lost_found";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                boolean approved = STATUS_APPROVED.equalsIgnoreCase(rs.getString("status"));

                Item item = new Item(
                        rs.getInt("id"),
                        rs.getString("item_name"),
                        rs.getString("found_by"),
                        rs.getString("date_found"),
                        rs.getString("description"),
                        approved
                );

                items.add(item);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Inserts a new item into the database.
     * The item will be stored with status = "Approved" or "Pending".
     */
    public static void addItem(Item item) {
        // validate date format before inserting
        if (!isValidDate(item.getDate())) {
            throw new IllegalArgumentException("Date must be in YYYY-MM-DD format.");
        }

        String sql = "INSERT INTO lost_found (item_name, found_by, date_found, description, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, item.getName());
            ps.setString(2, item.getFoundBy());
            ps.setString(3, item.getDate());
            ps.setString(4, item.getDescription());
            ps.setString(5, item.isApproved() ? STATUS_APPROVED : STATUS_PENDING);

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Marks an item as approved (or pending) by updating its status column.
     */
    public static void setApproved(int itemId, boolean approved) {
        String sql = "UPDATE lost_found SET status = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, approved ? STATUS_APPROVED : STATUS_PENDING);
            ps.setInt(2, itemId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Simple helper to ensure the date is in YYYY-MM-DD format.
     */
    private static boolean isValidDate(String date) {
        try {
            LocalDate.parse(date);
            return true;
        } catch (DateTimeParseException ex) {
            return false;
        }
    }
}