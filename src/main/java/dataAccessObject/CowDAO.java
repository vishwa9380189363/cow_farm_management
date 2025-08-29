package dataAccessObject;

import java.sql.Connection;
import modelLayer.Cow;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CowDAO {
	public List<Cow> getAllCows() {
        List<Cow> cows = new ArrayList<>();
        String query = "SELECT * FROM cows";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cow cow = new Cow(
                    rs.getInt("cow_id"),
                    rs.getString("name"),
                    rs.getString("breed"),
                    rs.getDate("birth_date"),
                    rs.getString("gender"),
                    rs.getString("status")
                );
                cows.add(cow);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return cows;
    }

    public boolean addCow(Cow cow) {
        String query = "INSERT INTO cows (name, breed, birth_date, gender, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, cow.getName());
            ps.setString(2, cow.getBreed());
            ps.setDate(3, cow.getBirthDate());
            ps.setString(4, cow.getGender());
            ps.setString(5, cow.getStatus());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

	private Connection getConnection() {
		return null;
	}

}
