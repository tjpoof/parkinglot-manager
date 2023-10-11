package src;
import org.junit.*;

import java.sql.SQLException;

import static junit.framework.TestCase.*;

public class ParkingDBTest {

    ParkingDB willOfD = new ParkingDB();
    //------------------------------------------------------------------------------------//
    @Test
    public void testRun(){
        willOfD.run();
    }

    @Test
    public void testGetTotalLotEntries(){
        willOfD.run();
        try {
            assertEquals(willOfD.getTotalLotEntries(), "Name: LotZero | Capacity: 6\nTotal Spots: 6\n");
        }
        catch(SQLException e){
            fail("SQLException thrown: getTotalLotEntries");
        }
    }

    @Test
    public void testDisplayLotTable(){


    }

    @Test
    public void testGetAllPersonsEntries(){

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
        try{
            willOfD.displayPersonTable();
        }
        catch(SQLException e){
            fail("SQLException thrown: displayPersonTable()");
        }
    }

    @Test
    public void testDisplayVehicleTable() {
        willOfD.run();
        try {
            willOfD.insertVehicle("unassigned", "Sh1760x", "Toyota", "Corolla", "2");
        } catch (SQLException e) {
            fail("SQLException thrown: insertVehicle");
        }
        try {
            //assertEquals(willOfD.displayVehicleTable(), "---------- VEHICLE DB TABLE ----------\nLot Permitted: unassigned | License Plate: Sh1760x | Make: Toyota | Model: Corolla | ID: 2");
            willOfD.displayVehicleTable();
        }
        catch(SQLException e){
            fail("SQLException thrown: displayVehicleTable()");
        }
    }




    //------------------------------------------------------------------------------------//




    @Test
    public void testDeleteLotEntry(){

    }
}
