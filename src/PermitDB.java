/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description The database
 */
package src;

import java.sql.*;

import static java.lang.Integer.parseInt;

public class PermitDB {
    Connection conn = null;
    private PersonDB personDB;


    public PermitDB(PersonDB personDB) {
        try {
            this.personDB = personDB;
            conn = DriverManager.getConnection("jdbc:sqlite:csc205.db");
            System.out.println("Opened database connection!");
            if (checkId() < 1000){createIdNumberTable();} //holds next id num
            System.out.println("increment IdNumber Table Created");
        } catch (SQLException e) {
            System.out.println("Error: PermitDB run() failed!");
        }
    }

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
     * PERMIT TABLE CODE
     *
     */

    //Another glorious note from the almighty dwarf Tau:
    //I will also test this for SQLExceptions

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
        String ownerName = personDB.searchPersonName(ownerID);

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