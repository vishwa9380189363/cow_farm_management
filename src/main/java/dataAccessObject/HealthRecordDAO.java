package dataAccessObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import modelLayer.HealthRecord;

public class HealthRecordDAO {
	public List<HealthRecord> getAllRecords() {
        List<HealthRecord> records = new ArrayList<>();
        String query = "SELECT * FROM health_records";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                HealthRecord hr = new HealthRecord(
                    rs.getInt("record_id"),
                    rs.getInt("cow_id"),
                    rs.getDate("date"),
                    rs.getString("type"),
                    rs.getString("description"),
                    rs.getString("veterinarian")
                );
                records.add(hr);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return records;
    }

    private Connection getConnection() {
		// TODO Auto-generated method stub
		return null;
	}

	public boolean addHealthRecord(HealthRecord hr) {
        String query = "INSERT INTO health_records (cow_id, date, type, description, veterinarian) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, hr.getCowId());
            ps.setDate(2, hr.getDate());
            ps.setString(3, hr.getType());
            ps.setString(4, hr.getDescription());
            ps.setString(5, hr.getVeterinarian());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
