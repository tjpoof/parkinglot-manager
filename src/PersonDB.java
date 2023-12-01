package src;

import java.sql.*;

import static java.lang.Integer.parseInt;

public class PersonDB {
    Connection conn = null;

    public PersonDB(){
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:csc205.db");
            createPersonTable();
            System.out.println("Person Table Created");
        } catch (SQLException e) {
            System.out.println("Error: PersonDB run() failed!");
        }
    }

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
        pstmt.close();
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
        stmt.close();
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

    public ResultSet getPeople() throws SQLException {
        String selectSQL = "SELECT * from Persons ORDER BY UPPER(name) ASC;";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);
        return rs;
    }

    public ResultSet getPeopleSearch(String searchKey) throws SQLException {
        String selectSQL = "SELECT * from Persons WHERE name LIKE '%" + searchKey + "%' ORDER BY UPPER(name) ASC;";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);
        return rs;
    }

    public ResultSet searchPersonNameById(String idNumber) throws SQLException {
        String selectSQL = "SELECT * FROM Persons WHERE idNumber = '" + idNumber + "';";
        System.out.println(selectSQL);
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(selectSQL);
        return rs;
    }


}
