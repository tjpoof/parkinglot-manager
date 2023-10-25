/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description The database
 */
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
            createPermitTable();
            System.out.println("Permit Table Created");
            if (checkId() < 1000){
            createIdNumberTable();} //holds next id num
            System.out.println("increment IdNumber Table Created");

        } catch (SQLException e) {
            System.out.println("Error: ParkingDB run() failed!");
        }
    } //TauDuelz: does not need to be tested

    public void delete() throws SQLException{
        try {
            String query = "DROP TABLE IF EXISTS ParkingLots, Persons, VehicleInfo, Permits;";
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(query);
        } catch (SQLException e) {
            System.out.println("Delete failed");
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

    public ResultSet getLotNames() throws SQLException {
        String selectSQL = "SELECT lotName from ParkingLots";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);
        return rs;
    }

    public ResultSet getPeople() throws SQLException {
        String selectSQL = "SELECT * from Persons";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);
        return rs;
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

    public void insertVehicle(String licensePlate, String make , String model, String idNumber) throws SQLException{
        String insertVehicle = "INSERT INTO VehicleInfo (licensePlate, make, model, idNumber) VALUES (?, ?, ?, ?);"; // default account
        PreparedStatement pstmt = conn.prepareStatement(insertVehicle);
        pstmt.setString(1, licensePlate);
        pstmt.setString(2, make);
        pstmt.setString(3, model);
        pstmt.setString(4, idNumber);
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
                    + "\nModel: " + rs.getString("model");
        }

        return plateRet;
    }

    public ResultSet searchVehicleTableById(String idNum) throws SQLException {
        String selectSQL = "SELECT * FROM VehicleInfo WHERE idNumber = '" + idNum + "';";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);
        return rs;

    }

    public void deleteVehicleEntry(String licensePlate) throws SQLException{
        String delEntry = "" + "DELETE FROM VehicleInfo WHERE licensePlate = '" + licensePlate + "';";
        Statement stmt = conn.createStatement();
        stmt.execute(delEntry);
    }

    public void deleteAllVehiclesForPerson(String idNum) throws SQLException{//deletes all cars registered to a person when person is deleted from system
        String delEntry = "" + "DELETE FROM VehicleInfo WHERE idNumber = '" + idNum + "';";
        Statement stmt = conn.createStatement();
        stmt.execute(delEntry);
    }

    /**
     *
     * CAR - OWNER RELATIONSHIP TABLE
     *
     */

    //Note from the greater dwarf Tau:
    // I don't think I can test these for output at this stage, not without a displayPanel/accessor method
    // I can, however, test for exceptions


    //im not sure if these will be needed anymore since vehicles are added directly to a person *mattie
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

    //Another glorious note from the almighty dwarf Tau:
    //I will also test this for SQLExceptions
    public void createPermitTable() throws SQLException {
        String createTable = "" + "CREATE TABLE IF NOT EXISTS Permits " +
                "(lotName VARCHAR(20), licensePlate VARCHAR(7), idNumber VARCHAR(10), permitID INTEGER(10), duration INTEGER(20), dateCreated VARCHAR(20));";
        Statement stat = conn.createStatement();
        stat.execute(createTable);
    }




    public void insertPermitTable(String lotName, String licensePlate, String idNumber, int permitID, int duration, String dateCreated) throws SQLException{
        String query = "INSERT INTO Permits(lotName, licensePlate, idNumber, permitID, duration, dateCreated) VALUES (?, ?, ?, ?, ?, ?);"; // default account
        PreparedStatement pstmt = conn.prepareStatement(query);
        pstmt.setString(1, lotName);
        pstmt.setString(2, licensePlate);
        pstmt.setString(3, idNumber);
        pstmt.setInt(4, permitID);
        pstmt.setInt(5, duration);
        pstmt.setString(6, dateCreated);
        pstmt.executeUpdate();
    }

    public void displayPermitTable() throws SQLException{
        String selectSQL = "SELECT * from Permits";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);

        System.out.println("---------- PERMIT DB TABLE ----------");
        while(rs.next()) {
            String Lot = "Lot Permitted: " + rs.getString("lotName") + " | License Plate: " + rs.getString("licensePlate") +
                    " | ID: " + rs.getString("idNumber") + " | Permit ID: " + rs.getInt("permitID") + " | Duration: " + rs.getInt("duration")
                    + " | Date Created: " + rs.getString("dateCreated");
            System.out.println(Lot);
        }
    }

    public void removePermitFromTable(String licensePlate) throws SQLException{
        String query = "" + "DELETE FROM Permits WHERE licensePlate = '" + licensePlate + "';";
        Statement stmt = conn.createStatement();
        stmt.execute(query);
    }

    public String searchPermitTable(String plate) throws SQLException{
        String query = "SELECT * FROM Permits WHERE licensePlate = '" + plate + "';";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        String plateReturn = "Permit not found!";
        String ownerID = rs.getString("idNumber");
        String ownerName = searchPersonName(ownerID);

        while(rs.next()) {
            plateReturn = "Vehicle Found!\n" + "Owner Name: " + ownerName + "\nDate Created: " + rs.getString("dateCreated") + "\nPermit ID: "
                    + rs.getInt("permitID") + "\nDuration: " + rs.getInt("duration") + " days";
        }

        return plateReturn;
    }

    public void renewPermit(String plate) throws SQLException{
        String query = "UPDATE Permits SET duration =  duration + 30 WHERE licensePlate = '" + plate + "';";
        Statement pstmt = conn.createStatement();
        pstmt.execute(query);
    }



    /**
     *
     * idNumber counter CODE
     *
     * Starts table and sets default start to 1000 then never runs again
     */
    public void createIdNumberTable() throws SQLException {
        String createTable = "" + "CREATE TABLE IF NOT EXISTS idCounter " +
                "( nextPermitID INTEGER(10), idNumber INTEGER(5));";
        Statement stat = conn.createStatement();
        stat.execute(createTable);
        stat.close();

        PreparedStatement ps =  conn.prepareStatement("insert into idCounter values(?, ?);");

            ps.setInt(1, 1000); // id should be an int
            ps.setInt(2, 1);
        ps.executeUpdate();

    }
    // gets the next permit number then increments the number so it never duplicates
    public int getIdNumber() throws SQLException {
        String query = "" + "select nextPermitID from idCounter WHERE idNumber =1; ";
        Statement stat = conn.createStatement();
        ResultSet rs = stat.executeQuery(query);
        int permit=1;
        while (rs.next()) {
            permit = rs.getInt("nextPermitID");
        }
        String query2 = "" + "UPDATE idCounter SET nextPermitID = nextPermitID +1 WHERE idNumber =1;";
        Statement stat2 = conn.createStatement();
        stat2.execute(query2);
        stat2.close();
        return permit;
    }

    public int checkId() throws SQLException{

       try {

           String query = "" + "select nextPermitID from idCounter WHERE idNumber =1; ";
           Statement stat = conn.createStatement();
           ResultSet rs = stat.executeQuery(query);
           int permit = 1;
           while (rs.next()) {
               permit = rs.getInt("nextPermitID");
           }
           return permit;
       }
       catch (SQLException ex){
           return -1;
        }

    }


}