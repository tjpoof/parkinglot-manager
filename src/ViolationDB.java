package src;

import java.sql.*;

public class ViolationDB extends PersonDB{
    private Connection conn = null;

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
                "(id INTEGER PRIMARY KEY AUTOINCREMENT, licensePlate VARCHAR(7), description VARCHAR(255), dateOccured VARCHAR(10), lotOccured VARCHAR(10));";

        Statement stmt = conn.createStatement();
        stmt.execute(createTable);
        String setInitialId = "INSERT INTO ViolationInfo (id, licensePlate, description, dateOccured) VALUES (1000, '', '', '');";

    }
    public void addViolation(String licensePlate, String description, String dateOccured, String lotOccured) throws SQLException {
        String insertViolation = "INSERT INTO ViolationInfo (licensePlate, description, dateOccured, lotOccured) VALUES (?, ?, ?, ?);";
        PreparedStatement pstmt = conn.prepareStatement(insertViolation);
        pstmt.setString(1, licensePlate);
        pstmt.setString(2, description);
        pstmt.setString(3, dateOccured);
        pstmt.setString(4, lotOccured);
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
                    " | Description: " + rs.getString("description") + " | Date: " + rs.getString("dateOccured") + " | Lot: " + rs.getString("lotOccured");
            System.out.println(violation);
        }
    }

    public ResultSet getViolationsByRecency() throws SQLException {
        String selectSQL = "SELECT * FROM ViolationInfo ORDER BY UPPER(dateOccured) ASC;";
        Statement stmt = conn.createStatement();
        return stmt.executeQuery(selectSQL);
    }

    public ResultSet getViolationCapacityInfo() throws SQLException{
        String selectSQL = "SELECT * FROM ViolationInfo";
        Statement stmt = conn.createStatement();
        return stmt.executeQuery(selectSQL);
    }

    public int getViolationLotCount(String lotName) throws SQLException{
        //String query = "SELECT COUNT(lotOccured) FROM ViolationInfo WHERE lotOccured = " + lotName + ";";\
        String query = "SELECT COUNT(lotOccured) FROM ViolationInfo WHERE lotOccured = ?";
        PreparedStatement pstmt = conn.prepareStatement(query);
        pstmt.setString(1, lotName);
        ResultSet rs = pstmt.executeQuery(query);
        int num = 0;
        while (rs.next()){
            System.out.print("IN VIOLATION DB: " + num);
            num = rs.getInt(1);
        }
        return num;
    }

}