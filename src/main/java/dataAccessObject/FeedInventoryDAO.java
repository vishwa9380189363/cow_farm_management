package dataAccessObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import modelLayer.FeedInventory;

public class FeedInventoryDAO {
	public List<FeedInventory> getAllFeedItems() {
        List<FeedInventory> items = new ArrayList<>();
        String query = "SELECT * FROM feed_inventory";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                FeedInventory fi = new FeedInventory(
                    rs.getInt("feed_id"),
                    rs.getString("feed_type"),
                    rs.getBigDecimal("quantity_kg"),
                    rs.getDate("last_updated"),
                    rs.getString("notes")
                );
                items.add(fi);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }

    private Connection getConnection() {
		// TODO Auto-generated method stub
		return null;
	}

	public boolean addFeedItem(FeedInventory fi) {
        String query = "INSERT INTO feed_inventory (feed_type, quantity_kg, last_updated, notes) VALUES (?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, fi.getFeedType());
            ps.setBigDecimal(2, fi.getQuantityKg());
            ps.setDate(3, fi.getLastUpdated());
            ps.setString(4, fi.getNotes());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
