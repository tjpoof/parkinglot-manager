package src;
import org.junit.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import static junit.framework.TestCase.*;

public class VehicleDBTest{
    //Arrange
    private static VehicleDB vehicleDB;
    @BeforeClass
    public static void setUp(){
        vehicleDB = new VehicleDB();
    }
    @After
    public void cleanUp(){
        try {
            vehicleDB.deleteVehicleEntry("1234567");
        } catch (SQLException e) {
            System.out.println("!");
        }
    }

    @Test
    public void createVehicleTable(){
        try {
            vehicleDB.createVehicleTable();
        } catch (SQLException e) {
            fail("createVehicleTable failed");
        }
    }

    @Test
    public void insertVehicle(){
        try {
            vehicleDB.insertVehicle("1234567", "TestMake", "TestModel", "1001");
        } catch (SQLException e) {
            fail("insertVehicle failed");
        }
    }

    @Test
    public void searchVehicleTable(){
        String str = null;
        try {
            str = vehicleDB.searchVehicleTable("1234567");
        } catch (SQLException e) {
            fail("searchVehicleTable failed");
        }
        assertNotNull(str);
    }

    @Test
    public void searchVehicleTableByID(){
        try {
            vehicleDB.searchVehicleTableById("1001");
        } catch (SQLException e) {
            fail("searchVehicleByID failed");
        }
    }

    @Test
    public void deleteVehicleEntry(){
        try {
            vehicleDB.insertVehicle("1234567", "TestMake", "TestModel", "1001");
            vehicleDB.deleteVehicleEntry("1234567");
        } catch (SQLException e) {
            fail("deleteVehicleEntry failed");
        }
    }

    @Test
    public void deleteAllVehiclesForPerson(){
        try {
            vehicleDB.deleteAllVehiclesForPerson("1001");
        } catch (SQLException e) {
            fail("deleteAllVehiclesForPerson failed");
        }
    }



}