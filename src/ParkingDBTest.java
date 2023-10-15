package src;
import org.junit.*;
import java.sql.SQLException;
import static junit.framework.TestCase.*;

public class ParkingDBTest {

    ParkingDB willOfD = new ParkingDB();

    //------------------------------------------------------------------------------------//

    //Lot Code Tests
    //getTotalLotEntries()
    //displayLotTable()
    //insertLot()
    //deleteLot()
    //searchLotTable()

    @Test
    public void testCreateLotTable(){
        willOfD.run();
        try {
            willOfD.createLotTable();
        }
        catch(SQLException e) {
            fail("SQLException thrown: createLotTable()");
        }
    }

    @Test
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
            willOfD.insertLot("Lot Zero", "100", "test");
        }
        catch(SQLException e){
            fail("SQLException thrown: insertLot()");
        }
        try {
            assertEquals("Lot Name: Lot Zero | Capacity: 100\nStatus: test\n", willOfD.searchLotTable("Lot Zero"));
        }
        catch(SQLException e){
            fail("SQLException thrown: displayLotTable()");
        }
    }

    @Test
    public void testDeleteLot(){
        willOfD.run();
        try{
            willOfD.delete();
        }
        catch(SQLException e){
            fail("SQLException thrown: deleteTable()");
        }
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
            willOfD.deleteLotEntry("Lot Zero");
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
    //getAllPersonsEntries()
    //createPersonTable()
    //insertPerson()
    //deletePersonEntry()
    //displayPersonTable()

    @Test
    public void testCreatePersonTable(){
        willOfD.run();
        try {
            willOfD.createPersonTable();
        }
        catch(SQLException e){
            fail("SQLException thrown: createPersonTable()");
        }
    }

    @Test
    public void testGetAllPersonsEntries(){
        willOfD.run();
        try {
            willOfD.createPersonTable();
            willOfD.deletePersonEntry("0");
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
            willOfD.deletePersonEntry("0");
            willOfD.insertPerson("0","Sh1760x","Caesaaaaaaaaa");
        }
        catch(SQLException e){
            fail("SQLException thrown: insertPerson()");
        }
        try {
            assertEquals("Name: Caesaaaaaaaaa | Vehicle Plate: Sh1760x | ID: 0\nTotal Persons: 1\n",willOfD.getAllPersonsEntries());
        }
        catch(SQLException e){
            fail("SQLException thrown: getAllPersonsEntries()");
        }

    }

    @Test
    public void testDeletePersonEntry(){
        willOfD.run();
        try {
            willOfD.createPersonTable();
        }
        catch(SQLException e){
            fail("SQLException thrown: createPersonTable()");
        }
        try{
            willOfD.deletePersonEntry("0");
        }
        catch(SQLException e){
            fail("SQLException thrown: deletePerson()");
        }
        try {
            assertEquals("Total Persons: 0\n",willOfD.getAllPersonsEntries());
        }
        catch(SQLException e){
            fail("SQLException thrown: getAllPersonsEntries()");
        }
    }


    //------------------------------------------------------------------------------------//

    //Vehicle Code tests
    //createVehicleTable() X
    //displayVehicleTable() X
    //searchVehicleTable()
    //insertVehicle()
    //deleteVehicleEntry()

    @Test
    public void testCreateVehicleTable(){
        willOfD.run();
        try {
            willOfD.createVehicleTable();
        }
        catch(SQLException e) {
            fail("SQLException thrown: createVehicleTable()");
        }
    }

    @Test
    public void testDisplayVehicleTable(){
        willOfD.run();
        try {
            willOfD.createVehicleTable();
        }
        catch(SQLException e) {
            fail("SQLException thrown: createVehicleTable()");
        }
        try {
            willOfD.displayVehicleTable();
        }
        catch(SQLException e){
            fail("SQLException thrown: displayVehicleTable()");
        }
    }

    @Test
    public void testInsertVehicle() {
        willOfD.run();
        try {
            willOfD.createVehicleTable();
        }
        catch(SQLException e) {
            fail("SQLException thrown: createVehicleTable()");
        }
        try {
            willOfD.deleteVehicleEntry("Sh1760x");
            willOfD.insertVehicle("Sh1760x","Toyota","Corolla","0");
        }
        catch(SQLException e){
            fail("SQLException thrown: insertVehicle()");
        }
    }

    @Test
    public void testSearchVehicleTable() {
        willOfD.run();
        try {
            willOfD.createVehicleTable();
        }
        catch(SQLException e) {
            fail("SQLException thrown: createVehicleTable()");
        }
        try {
            willOfD.deletePersonEntry("0");
            willOfD.deleteVehicleEntry("Sh1760x");
            willOfD.insertVehicle("Sh1760x","Toyota","Corolla","0");
            willOfD.insertPerson("0","Sh1760x", "Tau Duelz");
        }
        catch(SQLException e){
            fail("SQLException thrown: insertVehicle()");
        }
        try {
            assertEquals("Vehicle Found!\nOwner Name: Tau Duelz\nLicense Plate: Sh1760x\nMake: Toyota\nModel: Corolla",willOfD.searchVehicleTable("Sh1760x"));
        }
        catch(SQLException e){
            fail("SQLException thrown: searchVehicleTable");
        }
    }



    @Test
    public void testDeleteVehicle(){
        willOfD.run();
        try {
            willOfD.createVehicleTable();
        }
        catch(SQLException e) {
            fail("SQLException thrown: createVehicleTable()");
        }
        try {
            willOfD.deleteVehicleEntry("Sh1760x");
            willOfD.insertVehicle("Sh1760x","Toyota","Corolla","0");
        }
        catch(SQLException e){
            fail("SQLException thrown: insertVehicle()");
        }
        try {
            willOfD.deleteVehicleEntry("Sh1760x");
        }
        catch(SQLException e){
            fail("SQLException thrown: deleteVehicle()");
        }
        try {
            assertEquals("Vehicle not found!",willOfD.searchVehicleTable("Sh1760x"));
        }
        catch(SQLException e) {
            fail("SQLException thrown: searchVehicleTable");
        }
    }


    //------------------------------------------------------------------------------------//

    //Car-Owner tests
    //createCarOwnerTable()
    //insertOwnerInfo()

    /*
    @Test
    public void testCreateCarOwnerTable(){
        willOfD.run();
        try {
            willOfD.createCarOwnerTable();
        }
        catch(SQLException e) {
            fail("SQLException thrown: createCarOwnerTable()");
        }
    }
    */
/*
    @Test
    public void insertOwnerInfo(){
        willOfD.run();
        try {
            willOfD.createCarOwnerTable();
        }
        catch(SQLException e) {
            fail("SQLException thrown: createCarOwnerTable()");
        }
        try {
            willOfD.insertOwnerInfo("0","Munky","Sh1760x");
        }
        catch(SQLException e){
            fail("SQLException thrown: insertOwnerInfo()");
        }
    }
    */

    //------------------------------------------------------------------------------------//

    //Permit Code tests
    //createPermitTable()

    @Test
    public void testCreatePermitTable(){
        willOfD.run();
        try {
            willOfD.createPermitTable();
        }
        catch(SQLException e){
            fail("SQLException thrown: createPermitTable()");
        }
    }

    //------------------------------------------------------------------------------------//

}
