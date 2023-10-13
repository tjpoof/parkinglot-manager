package src;

import java.sql.*;

import static java.lang.Integer.parseInt;

public class ParkingDB {
    Connection conn = null;

    public void run() {
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:csc205.db");
            System.out.println("Opened database connection!");
            createLotTable();
            System.out.println("Lot Table Created");
            createPersonTable();
            System.out.println("Person Table Created");
            createVehicleTable();
            System.out.println("Vehicle Table Created");

        } catch (SQLException e) {
            System.out.println("Error: ParkingDB run() failed!");
        }
    }

    /**
     *
     * LOT CODE
     *
     */
    public String getTotalLotEntries() throws SQLException {
        String lots = "";
        int totalNum = 0;
        String getEntries = "" + "SELECT * FROM ParkingLots";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(getEntries);
        while(rs.next()) {
            lots += "Name: " + rs.getString("lotName") + " | Capacity: " + rs.getString("capacity") + '\n';
            totalNum += parseInt(rs.getString("capacity"));
        }
        return lots + "Total Spots: " + totalNum + '\n';
    }


    public void deleteLotEntry(String lotName) throws SQLException{
        String delLotTable = "" + "DELETE FROM ParkingLots WHERE lotName = '" + lotName + "';";
        Statement stmt = conn.createStatement();
        stmt.execute(delLotTable);
    }

    public void createLotTable() throws SQLException {
        String createLotTable = "" + "CREATE TABLE IF NOT EXISTS ParkingLots " +
                "( lotName VARCHAR(20) UNIQUE, capacity integer(20), status VARCHAR(20) );";
        Statement stat = conn.createStatement();
        stat.execute(createLotTable);
    }

    public void insertLot(String lotName, String capacity, String status) throws SQLException{
        String insertLot = "INSERT INTO ParkingLots (lotName, capacity, status) VALUES (?, ?, ?)"; // default account
        PreparedStatement pstmt = conn.prepareStatement(insertLot);
        pstmt.setString(1, lotName);
        pstmt.setString(2, capacity);
        pstmt.setString(3, status);
        pstmt.executeUpdate();
        pstmt.close();
    }

    public String displayLotTable() throws SQLException{
        String selectSQL = "SELECT * from ParkingLots";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);

        System.out.println("---------- LOT DB TABLE ----------");
        String lot = "";
        while(rs.next()) {
            lot += "Lot Name: " + rs.getString("lotName") + " | Capacity: " + rs.getString("capacity") +
                    "\nStatus: " + rs.getString("status") +'\n';
        }
        System.out.println(lot);
        stmt.close();
        rs.close();
        return lot;
    }

    public String searchLotTable(String name) throws SQLException{
        String selectSQL = "SELECT * FROM ParkingLots WHERE lotName = '" + name + "';";
        System.out.println(selectSQL);
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);
        String Lot = "Empty";
        while(rs.next()) {
            Lot = "Lot Name: " + rs.getString("lotName") + " | Capacity: " + rs.getString("capacity") +
                    " | Status: " + rs.getString("status") + '\n';
        }
        return Lot;
    }

    /**
     *
     * PERSONTABLE CODE
     *
     */
    public void createPersonTable() throws SQLException {
        String createTable = "" + "CREATE TABLE IF NOT EXISTS Persons " +
                "( idNumber VARCHAR(10) UNIQUE, licensePlate VARCHAR(7), name VARCHAR(20) );";
        Statement stat = conn.createStatement();
        stat.execute(createTable);
    }

    public void insertPerson(String idNumber, String licensePlate, String name) throws SQLException{
        String insertLot = "INSERT INTO Persons (idNumber, licensePlate, name) VALUES (?, ?, ?);"; // default account
        PreparedStatement pstmt = conn.prepareStatement(insertLot);
        pstmt.setString(1, idNumber);
        pstmt.setString(2, licensePlate);
        pstmt.setString(3, name);
        pstmt.executeUpdate();
    }

    public String getAllPersonsEntries() throws SQLException {
        String people = "";
        int totalNum = 0;
        String getEntries = "" + "SELECT * FROM Persons";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(getEntries);
        while(rs.next()) {
            people += "Name: " + rs.getString("name") + " | Vehicle Plate: "
                    + rs.getString("licensePlate") + " | ID: " + rs.getString("idNumber") + '\n';

            totalNum++;
        }
        return people + "Total Persons: " + totalNum + '\n';
    }

    public void deletePersonEntry(String idNumber) throws SQLException{
        String delEntry = "" + "DELETE FROM Persons WHERE idNumber = '" + idNumber + "';";
        Statement stmt = conn.createStatement();
        stmt.execute(delEntry);
    }

    public String searchPersonName(String idNumber) throws SQLException {
        String selectSQL = "SELECT * FROM Persons WHERE idNumber = '" + idNumber + "';";
        System.out.println(selectSQL);
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);

        String name = rs.getString("name");
        return name;
    }

        public void displayPersonTable() throws SQLException{
        String selectSQL = "SELECT * from Persons";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);

        System.out.println("---------- Person DB TABLE ----------");
        while(rs.next()) {
            String People = "Name: " + rs.getString("name") + " | Vehicle Plate: "
                    + rs.getString("licensePlate") + " | ID: " + rs.getString("idNumber");
            System.out.println(People);
        }
    }


    /**
     *
     * VEHICLEINFO CODE
     *
     */
    public void createVehicleTable() throws SQLException {
        String createTable = "" + "CREATE TABLE IF NOT EXISTS VehicleInfo " +
                "( lotPermitted VARCHAR(20) , licensePlate VARCHAR(7) UNIQUE, make VARCHAR(20), model VARCHAR(20), idNumber VARCHAR(10));";
        Statement stat = conn.createStatement();
        stat.execute(createTable);
    }

    public void insertVehicle(String lotPermitted , String licensePlate, String make , String model, String idNumber) throws SQLException{
        String insertVehicle = "INSERT INTO VehicleInfo (lotPermitted, licensePlate, make, model, idNumber) VALUES (?, ?, ?, ?, ?);"; // default account
        PreparedStatement pstmt = conn.prepareStatement(insertVehicle);
        pstmt.setString(1, lotPermitted);
        pstmt.setString(2, licensePlate);
        pstmt.setString(3, make);
        pstmt.setString(4, model);
        pstmt.setString(5, idNumber);
        pstmt.executeUpdate();
    }

    public void displayVehicleTable() throws SQLException{
        String selectSQL = "SELECT * from VehicleInfo";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);

        System.out.println("---------- VEHICLE DB TABLE ----------");
        while(rs.next()) {
            String Lot = "Lot Permitted: " + rs.getString("lotPermitted") + " | License Plate: " + rs.getString("licensePlate") +
                    " | Make: " + rs.getString("make") + " | Model: " + rs.getString("model") + " | ID: " + rs.getString("idNumber");
            System.out.println(Lot);
        }
    }

    public String searchVehicleTable(String plate) throws SQLException{
        String selectSQL = "SELECT * FROM VehicleInfo WHERE licensePlate = '" + plate + "';";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);

        String plateRet = "Vehicle not found!";
        String ownerID = rs.getString("idNumber");

        String ownerName = searchPersonName(ownerID);

        while(rs.next()) {
            plateRet = "Vehicle Found!\nOwner Name: " + ownerName + "\nLicense Plate: " + rs.getString("licensePlate") + "\nMake: " + rs.getString("make")
                    + "\nModel: " + rs.getString("model") + "\nLot Assigned to: " + rs.getString("lotPermitted");
        }

        return plateRet;
    }

    public void deleteVehicleEntry(String licensePlate) throws SQLException{
        String delEntry = "" + "DELETE FROM VehicleInfo WHERE licensePlate = '" + licensePlate + "';";
        Statement stmt = conn.createStatement();
        stmt.execute(delEntry);
    }

    /**
     *
     * CAR - OWNER RELATIONSHIP TABLE
     *
     */
    public void createCarOwnerTable() throws SQLException {
        String createTable = "" + "CREATE TABLE IF NOT EXISTS CarOwner " +
                "( idNumber VARCHAR(10), name VARCHAR(20), licensePlate(7));";
        Statement stat = conn.createStatement();
        stat.execute(createTable);
    }

    public void insertOwnerInfo(String idNumber, String name, String licensePlate) throws SQLException{
        String insertOwner = "INSERT INTO OwnerInfo (idNumber, name, licensePlate) VALUES (?, ?, ?);"; // default account
        PreparedStatement pstmt = conn.prepareStatement(insertOwner);
        pstmt.setString(1, idNumber);
        pstmt.setString(2, name);
        pstmt.setString(3, licensePlate);
        pstmt.executeUpdate();
    }


    /**
     *
     * PERMIT TABLE CODE
     *
     */
    public void createPermitTable() throws SQLException {
        String createLotTable = "" + "CREATE TABLE IF NOT EXISTS Permits " +
                "( lotName VARCHAR(20), lisencePlate VARCHAR(7), idNumber VARCHAR(10), duration VARCHAR(20);";
        Statement stat = conn.createStatement();
        stat.execute(createLotTable);
    }



}