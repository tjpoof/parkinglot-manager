package src;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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
                "(id INTEGER PRIMARY KEY AUTOINCREMENT, licensePlate VARCHAR(7), description VARCHAR(255), dateOccurred VARCHAR(10), lotOccurred VARCHAR(10));";

        Statement stmt = conn.createStatement();
        stmt.execute(createTable);
        String setInitialId = "INSERT INTO ViolationInfo (id, licensePlate, description, dateOccurred) VALUES (1000, '', '', '');";

    }
    public void addViolation(String licensePlate, String description, String dateOccurred, String lotOccurred) throws SQLException {
        String insertViolation = "INSERT INTO ViolationInfo (licensePlate, description, dateOccurred, lotOccurred) VALUES (?, ?, ?, ?);";
        PreparedStatement pstmt = conn.prepareStatement(insertViolation);
        pstmt.setString(1, licensePlate);
        pstmt.setString(2, description);
        pstmt.setString(3, dateOccurred);
        pstmt.setString(4, lotOccurred);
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
                    " | Description: " + rs.getString("description") + " | Date: " + rs.getString("dateOccurred") + " | Lot: " + rs.getString("lotOccurred");
            System.out.println(violation);
        }
    }

    public ResultSet getViolationsByRecency() throws SQLException {
        String selectSQL = "SELECT * FROM ViolationInfo ORDER BY UPPER(dateOccurred) ASC;";
        Statement stmt = conn.createStatement();
        return stmt.executeQuery(selectSQL);
    }

    public ResultSet getViolationCapacityInfo() throws SQLException{
        String selectSQL = "SELECT * FROM ViolationInfo";
        Statement stmt = conn.createStatement();
        return stmt.executeQuery(selectSQL);
    }

    public int getViolationLotCount(String lotName) throws SQLException{
        //String query = "SELECT COUNT(lotOccurred) FROM ViolationInfo WHERE lotOccurred = " + lotName + ";";
        String query = "SELECT COUNT(lotOccurred) FROM ViolationInfo WHERE lotOccurred = ?";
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

    public List getLotNamesForVio() throws SQLException {
        String selectSQL = "SELECT lotName from ParkingLots";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);

        List<String> lotNames = new ArrayList<String>();
        String lotName;
        while (rs.next() ) {
            lotName = rs.getString("lotName");
            lotNames.add(lotName);
        }
        stmt.close();
        return lotNames;
    }

    public int getViolationLotCountRemak(String inLotName) throws SQLException{
        String query2 = "SELECT COUNT(id) AS total FROM ViolationInfo WHERE lotOccurred = '" + inLotName + "';";
        Statement stmts = conn.createStatement();
        ResultSet rs2 = stmts.executeQuery(query2);
        rs2.next();
        int num = rs2.getInt("total");
        System.out.print("num from DB  :" + num  + "\n");

        stmts.close();
        return num;
    }
}