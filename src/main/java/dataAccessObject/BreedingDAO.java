package dataAccessObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import modelLayer.Breeding;
import modelLayer.Breeeding;

public class BreedingDAO {
	public List<Breeding> getAllBreedingRecords() {
        List<Breeding> records = new ArrayList<>();
        String query = "SELECT * FROM breeding_records";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Breeding br = new Breeding(
                    rs.getInt("breeding_id"),
                    rs.getInt("cow_id"),
                    rs.getInt("mate_id"),
                    rs.getDate("breeding_date"),
                    rs.getDate("expected_due_date"),
                    rs.getDate("actual_birth_date"),
                    rs.getInt("offspring_count")
                );
                records.add(br);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return records;
    }

    public boolean addBreedingRecord(Breeding br) {
        String query = "INSERT INTO breeding_records (cow_id, mate_id, breeding_date, expected_due_date, actual_birth_date, offspring_count) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, br.getCowId());
            ps.setInt(2, br.getMateId());
            ps.setDate(3, br.getBreedingDate());
            ps.setDate(4, br.getExpectedDueDate());
            ps.setDate(5, br.getActualBirthDate());
            ps.setInt(6, br.getOffspringCount());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
