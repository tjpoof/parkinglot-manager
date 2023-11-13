package src;

import java.sql.*;

import static java.lang.Integer.parseInt;

public class LotDB {
    Connection conn = null;
    public LotDB(){
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:csc205.db");
            createLotTable();
            System.out.println("Lot Table Created");
            createLotPermitTable();;
            System.out.println("LotPermit Table Created");
        } catch (SQLException e) {
            System.out.println("Error: LotDB run() failed!");
        }
    }

    public void dropLotTable() throws SQLException {
        String query = "DROP TABLE ParkingLots";
        Statement stmt = conn.createStatement();
        stmt.execute(query);
    }

    public ResultSet getTotalLotEntries() throws SQLException {
        String getEntries = "" + "SELECT * FROM ParkingLots";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(getEntries);
        return rs;
    }


    public void deleteLotEntry(String lotName) throws SQLException{
        String delLotTable = "" + "DELETE FROM ParkingLots WHERE lotName = '" + lotName + "';";
        Statement stmt = conn.createStatement();
        stmt.execute(delLotTable);
    }


    public String createLotTable() throws SQLException {
        String createLotTable = "" + "CREATE TABLE IF NOT EXISTS ParkingLots " +
                "( lotName VARCHAR(20) UNIQUE, commuterCapacity INTEGER(20), employeeCapacity INTEGER(20), studentCapacity INTEGER(20) , status VARCHAR(20), totalCapacity INT(20) );";
        Statement stat = conn.createStatement();
        stat.execute(createLotTable);
        return "Success!";
    }

    // FIXME: 10% Employee, 80% Student, 10% Commuter
    public void insertLot(String lotName, int commuterCapacity, int employeeCapacity, int studentCapacity, String status, int totalCapacity) throws SQLException{
        String insertLot = "INSERT INTO ParkingLots (lotName, commuterCapacity, employeeCapacity, studentCapacity, status, totalCapacity) VALUES (?, ?, ?, ?, ?, ?)"; // default account
        PreparedStatement pstmt = conn.prepareStatement(insertLot);
        pstmt.setString(1, lotName);
        pstmt.setInt(2, commuterCapacity);
        pstmt.setInt(3, employeeCapacity);
        pstmt.setInt(4, studentCapacity);
        pstmt.setString(5, status);
        pstmt.setInt(6, totalCapacity);
        pstmt.executeUpdate();
        pstmt.close();
    }

    public ResultSet getLotCapacityInfo() throws SQLException{
        String selectSQL = "SELECT * FROM ParkingLots";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);
        return rs;
    }

    public ResultSet getLotNames() throws SQLException {
        String selectSQL = "SELECT lotName from ParkingLots";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);
        return rs;
    }

    public void createLotPermitTable() throws SQLException {
        String createLotTable = "" + "CREATE TABLE IF NOT EXISTS LotPermit " +
                "(permitID VARCHAR(7), LotName VARCHAR(20));";
        Statement stat = conn.createStatement();
        stat.execute(createLotTable);
    }
}
