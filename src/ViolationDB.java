package src;

import java.sql.*;

public class ViolationDB extends PersonDB{
    Connection conn = null;

    public ViolationDB() {
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:csc205.db");
            createViolationTable();
            System.out.println("Violation Table Created");
        } catch (SQLException e) {
            System.out.println("Error: ViolationDB constructor failed!");
        }
    }

    public void createViolationTable() throws SQLException {

        String createTable = "CREATE TABLE IF NOT EXISTS ViolationInfo " +
                "(id INTEGER PRIMARY KEY AUTOINCREMENT, licensePlate VARCHAR(7), description VARCHAR(255), dateOccured VARCHAR(10));";

        Statement stmt = conn.createStatement();
        stmt.execute(createTable);
        String setInitialId = "INSERT INTO ViolationInfo (id, licensePlate, description, dateOccured) VALUES (1000, '', '', '');";

    }
    public void addViolation(String licensePlate, String description, String dateOccured) throws SQLException {
        String insertViolation = "INSERT INTO ViolationInfo (licensePlate, description, dateOccured) VALUES (?, ?, ?);";
        PreparedStatement pstmt = conn.prepareStatement(insertViolation);
        pstmt.setString(1, licensePlate);
        pstmt.setString(2, description);
        pstmt.setString(3, dateOccured);
        pstmt.executeUpdate();
        pstmt.close();
    }

    public void deleteViolation(String licensePlate) throws SQLException {
        String delEntry = "DELETE FROM ViolationInfo WHERE licensePlate = '" + licensePlate + "';";
        PreparedStatement pstmt = conn.prepareStatement(delEntry);
        pstmt.executeUpdate();
        pstmt.close();

    }

    public void displayViolationTable() throws SQLException {
        String selectSQL = "SELECT * FROM ViolationInfo";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);

        System.out.println("---------- VIOLATION DB TABLE ----------");
        while (rs.next()) {
            String violation =  " | License Plate: " + rs.getString("licensePlate") +
                    " | Description: " + rs.getString("description") + " | Date: " + rs.getString("dateOccured");
            System.out.println(violation);
        }
    }

    public ResultSet getViolationsByLicensePlate(String licensePlate) throws SQLException {
        String selectSQL = "SELECT * FROM ViolationInfo WHERE licensePlate = ?";
        PreparedStatement pstmt = conn.prepareStatement(selectSQL);
        pstmt.setString(1, licensePlate);
        return pstmt.executeQuery();
    }

    public ResultSet getViolations() throws SQLException {
        String selectSQL = "SELECT * FROM ViolationInfo ORDER BY UPPER(id) ASC;";
        Statement stmt = conn.createStatement();
        return stmt.executeQuery(selectSQL);
    }

    public ResultSet getViolationsByRecency() throws SQLException {
        String selectSQL = "SELECT * FROM ViolationInfo ORDER BY UPPER(dateOccured) ASC;";
        Statement stmt = conn.createStatement();
        return stmt.executeQuery(selectSQL);
    }

}
