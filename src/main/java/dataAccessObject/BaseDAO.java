package dataAccessObject;

import java.sql.*;

public class BaseDAO {
	protected Connection getConnection() throws SQLException {
        return jdbcconnection.DBconnection.getConnection();
    }

    protected void closeResources(ResultSet rs, Statement stmt, Connection conn) {
        try { if (rs != null) rs.close(); } catch (Exception e) {}
        try { if (stmt != null) stmt.close(); } catch (Exception e) {}
        try { if (conn != null) conn.close(); } catch (Exception e) {}
    }


}



