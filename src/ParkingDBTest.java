package src;
import org.junit.*;
import java.sql.SQLException;
import static junit.framework.TestCase.*;

public class ParkingDBTest {

    ParkingDB willOfD = new ParkingDB();
    //------------------------------------------------------------------------------------//

    //Lot Code Tests

    @Test //This one also tests createLotTable();
    public void testGetTotalLotEntries(){ //Tests createLotTable() and getTotalLotEntries()
        willOfD.run();
        try {
            willOfD.createLotTable();
        }
        catch(SQLException e) {
            fail("SQLException thrown: createLotTable()");
        }

        try {
            assertEquals(willOfD.getTotalLotEntries(), "Total Spots: 0\n");
        }
        catch(SQLException e){
            fail("SQLException thrown: getTotalLotEntries");
        }
    }

    @Test
    public void testDisplayLotTable(){
        willOfD.run();
        try{
            willOfD.createLotTable();
        }
        catch(SQLException e){
            fail("SQLException thrown: createLotTable()");
        }

        try {
            assertEquals("", willOfD.displayLotTable());
        }
        catch(SQLException e){
            fail("SQLException thrown: displayLotTable()");
        }
    }

    @Test
    public void testInsertLot() {
        willOfD.run();
        try{
            willOfD.createLotTable();
        }
        catch(SQLException e){
            fail("SQLException thrown: createLotTable()");
        }
        try {
            willOfD.insertLot("Lot Zero", "10", "TEST");
        }
        catch(SQLException e){
            fail("SQLException thrown: insertLot()");
        }
        try {
            assertEquals("Lot Name: Lot Zero | Capacity: 10\nStatus: TEST\n", willOfD.displayLotTable());
        }
        catch(SQLException e){
            fail("SQLException thrown: displayLotTable()");
        }
    }

    @Test
    public void testDeleteLot(){
        willOfD.run();
        try{
            willOfD.createLotTable();
        }
        catch(SQLException e){
            fail("SQLException thrown: createLotTable()");
        }
        try {
            willOfD.deleteLotEntry("Lot Zero");
        }
        catch(SQLException e){
            fail("SQLException thrown: deleteLot()");
        }
        try {
            assertEquals("", willOfD.displayLotTable());
        }
        catch(SQLException e){
            fail("SQLException thrown: displayLotTable()");
        }
    }
    @Test
    public void testSearchLotTable(){
        willOfD.run();
        try{
            willOfD.createLotTable();
        }
        catch(SQLException e){
            fail("SQLException thrown: createLotTable()");
        }
        try {
            willOfD.insertLot("Lot Zero", "10", "TEST");
        }
        catch(SQLException e){
            fail("SQLException thrown: insertLot()");
        }
        try {
            assertEquals("Lot Name: Lot Zero | Capacity: 10 | Status: TEST\n", willOfD.searchLotTable("Lot Zero"));
        }
        catch(SQLException e){
            fail("SQLException thrown: searchLotTable()");
        }
        try {
            willOfD.deleteLotEntry("Lot Zero");
        }
        catch(SQLException e) {
            fail("SQLException thrown: deleteLotEntry()");
        }

    }

    //------------------------------------------------------------------------------------//

    //Person Code tests
    //getAllPersonsEntries() X
    //createPersonTable() X
    //insertPerson()
    //deletePersonEntry()
    //displayPersonTable() X

    /* My beloved:

    try {

        }
        catch(SQLException e){
            fail("SQLException thrown: ");
        }

     */

    @Test //Also tests createPersonTable()
    public void testGetAllPersonsEntries(){
        willOfD.run();
        try {
            willOfD.createPersonTable();
        }
        catch(SQLException e){
            fail("SQLException thrown: createPersonTable()");
        }
        try {
            assertEquals("Total Persons: 0\n",willOfD.getAllPersonsEntries());
        }
        catch(SQLException e){
            fail("SQLException thrown: getAllPersonsEntries()");
        }
    }
    @Test
    public void testDisplayPersonTable(){
        willOfD.run();
        try {
            willOfD.createPersonTable();
        }
        catch(SQLException e){
            fail("SQLException thrown: createPersonTable()");
        }
        try {
            willOfD.displayPersonTable();
        }
        catch(SQLException e){
            fail("SQLException thrown: displayPersonTable()");
        }
    }

    @Test
    public void testInsertPerson(){
        willOfD.run();
        try {
            willOfD.createPersonTable();
        }
        catch(SQLException e){
            fail("SQLException thrown: createPersonTable()");
        }
        try {
            willOfD.displayPersonTable();
        }
        catch(SQLException e){
            fail("SQLException thrown: insertPerson()");
        }
    }

}
