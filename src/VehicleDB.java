package src;

import java.sql.*;

import static java.lang.Integer.parseInt;

public class VehicleDB extends PersonDB {
    Connection conn = null;

    public VehicleDB(){
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:csc205.db");
            createVehicleTable();
            System.out.println("Vehicle Table Created'");
        } catch (SQLException e) {
            System.out.println("Error: VehicleDB run() failed!");
        }
    }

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

}
