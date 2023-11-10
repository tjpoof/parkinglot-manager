/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description The database
 */
package src;

import java.sql.*;

public class PermitDB {
    Connection conn = null;
    private PersonDB personDB;


    public PermitDB(PersonDB personDB) {
        try {
            this.personDB = personDB;
            conn = DriverManager.getConnection("jdbc:sqlite:csc205.db");
            System.out.println("Opened database connection!");
            createPermitTable();
            if (checkId() < 1000) {
                createIdNumberTable();
            } //holds next id num
            System.out.println("increment IdNumber Table Created");
        } catch (SQLException e) {
            System.out.println("Error: PermitDB run() failed!");
        }
    }

    public void insertPermitTable(String parkingLot, String licensePlate, String idNumber, int permitID, int duration, String dateCreated) throws SQLException {
        String query = "INSERT INTO Permits(parkingLot, licensePlate, idNumber, permitID, duration, dateCreated) VALUES (?, ?, ?, ?, ?, ?);"; // default account
        PreparedStatement pstmt = conn.prepareStatement(query);
        pstmt.setString(1, parkingLot);
        pstmt.setString(2, licensePlate);
        pstmt.setString(3, idNumber);
        pstmt.setInt(4, permitID);
        pstmt.setInt(5, duration);
        pstmt.setString(6, dateCreated);
    }

    public void delete() throws SQLException {
        try {
            String query = "DROP TABLE IF EXISTS ParkingLots, Persons, VehicleInfo, Permits;";
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(query);
        } catch (SQLException e) {
            System.out.println("Delete failed");
        }
    }


    /**
     * PERMIT TABLE CODE
     */
    // String personID, String permitID, String permitType, String permitExpiration
    public void createPermitTable() throws SQLException {
        String createTable = "" + "CREATE TABLE IF NOT EXISTS Permits " +
                "( name VARCHAR(20), permitID VARCHAR(10) UNIQUE, permitType VARCHAR(15), permitExpiration VARCHAR(10));";
        Statement stmt = conn.createStatement();
        stmt.execute(createTable);
    }

    public void insertPermit(String name, String permitID, String permitType, String permitExpiration) throws SQLException {
        String insertTable = "INSERT INTO Permits (name, permitID, permitType, permitExpiration) VALUES (?, ?, ?, ?);";
        PreparedStatement pstmt = conn.prepareStatement(insertTable);
        pstmt.setString(1, name);
        pstmt.setString(2, permitID);
        pstmt.setString(3, permitType);
        pstmt.setString(4, permitExpiration);
        pstmt.executeUpdate();
    }

    public void displayPermitTable() throws SQLException {
        String selectSQL = "SELECT * from Permits";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);

        System.out.println("---------- PERMIT DB TABLE ----------");
        while (rs.next()) {
            String row = "Name: " + rs.getString("name") + " | Permit ID: " + rs.getString("permitID") + " | Permit Type: " +
                    rs.getString("permitType") + " | Expiration Date: " + rs.getString("permitExpiration");
            System.out.println(row);
        }
    }

    public void removePermitForPerson(String permitID) throws SQLException {
        Statement stmt = conn.createStatement();

        String typeReset = "UPDATE Permits SET permitType = '' WHERE permitID = '" + permitID + "';";
        stmt.execute(typeReset);

        String expirationReset = "UPDATE Permits SET permitExpiration = '' WHERE permitID = '" + permitID + "';";
        stmt.execute(expirationReset);

        String query = "UPDATE Permits SET permitID = 'N/A' WHERE permitID = '" + permitID + "';";
        stmt.execute(query);

        String query2 = "UPDATE Persons SET idNumber = 'N/A' WHERE idNumber = '" + permitID +"';";
        stmt.execute(query2);
    }

    public void removePermitEntry(String name, String permitID) throws SQLException {
        String query = "DELETE FROM Permits WHERE (permitID = '" + permitID + "' AND name = '" + name + "');";
        Statement stmt = conn.createStatement();
        stmt.execute(query);
    }

    public void setPermitType(String permitID, String permitType) throws SQLException {
        String query = "UPDATE Permits SET permitType = '" + permitType + "' WHERE permitID = '" + permitID + "';";
        Statement stmt = conn.createStatement();
        stmt.execute(query);
    }

    public void setPermitExpiration(String permitID, String permitExpiration) throws SQLException {
        String query = "UPDATE Permits SET permitExpiration = '" + permitExpiration + "' WHERE permitID = '" + permitID + "';";
        Statement stmt = conn.createStatement();
        stmt.execute(query);
    }

    public void setPermitID(String name, String oldPermitID, String newPermitID) throws SQLException {
        String query = "UPDATE Permits SET permitID = '" + newPermitID + "' WHERE permitID = '" + oldPermitID + "' AND name = '" + name + "';";
        Statement stmt = conn.createStatement();
        stmt.execute(query);

        String query2 = "UPDATE Persons SET idNumber = '" + newPermitID + "' WHERE idNumber = '" + oldPermitID + "' AND name = '" + name + "';";
        stmt.execute(query2);
    }

    public ResultSet getPermitSearch(String searchKey) throws SQLException {
        String selectSQL = "SELECT * from Permits WHERE name LIKE '%" + searchKey + "%';";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);
        return rs;
    }

    public String searchPermitTable(String plate) throws SQLException {
        String query = "SELECT * FROM Permits WHERE licensePlate = '" + plate + "';";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        String plateReturn = "Permit not found!";
        String ownerID = rs.getString("idNumber");
        String ownerName = personDB.searchPersonName(ownerID);

        while (rs.next()) {
            plateReturn = "Vehicle Found!\n" + "Owner Name: " + ownerName + "\nDate Created: " + rs.getString("dateCreated") + "\nPermit ID: "
                    + rs.getInt("permitID") + "\nDuration: " + rs.getInt("duration") + " days";
        }

        return plateReturn;
    }

    public ResultSet getPermits() throws SQLException {
        String selectSQL = "SELECT * from Permits";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);
        return rs;
    }

    /**
     * idNumber counter CODE
     * <p>
     * Starts table and sets default start to 1000 then never runs again
     */
    public void createIdNumberTable() throws SQLException {
        String createTable = "" + "CREATE TABLE IF NOT EXISTS idCounter " +
                "( nextPermitID INTEGER(10), idNumber INTEGER(5));";
        Statement stat = conn.createStatement();
        stat.execute(createTable);
        stat.close();

        PreparedStatement ps = conn.prepareStatement("insert into idCounter values(?, ?);");

        ps.setInt(1, 1000); // id should be an int
        ps.setInt(2, 1);
        ps.executeUpdate();

    }

    // gets the next permit number then increments the number so it never duplicates
    public int getIdNumber() throws SQLException {
        String query = "" + "select nextPermitID from idCounter WHERE idNumber =1; ";
        Statement stat = conn.createStatement();
        ResultSet rs = stat.executeQuery(query);
        int permit = 1;
        while (rs.next()) {
            permit = rs.getInt("nextPermitID");
        }
        String query2 = "" + "UPDATE idCounter SET nextPermitID = nextPermitID +1 WHERE idNumber =1;";
        Statement stat2 = conn.createStatement();
        stat2.execute(query2);
        stat2.close();
        return permit;
    }

    public int checkId() throws SQLException {

        try {

            String query = "" + "select nextPermitID from idCounter WHERE idNumber =1; ";
            Statement stat = conn.createStatement();
            ResultSet rs = stat.executeQuery(query);
            int permit = 1;
            while (rs.next()) {
                permit = rs.getInt("nextPermitID");
            }
            return permit;
        } catch (SQLException ex) {
            return -1;
        }
    }
}