/**
 * @author James Donlon, Matthew Hobden, Tau Duelz, Sean Diep, TJ Harrison
 * @description File to hold tests for the program
 */
package src;
import org.junit.*;
import java.sql.SQLException;
import static org.junit.Assert.*;

public class TestFile {
static LotDB cardinalLot;
static PersonDB cardinalPerson;
static PermitDB cardinalPermit;
static VehicleDB cardinalVehicle;

@BeforeClass
public static void testSetup(){
    cardinalLot = new LotDB();
    cardinalPerson = new PersonDB();
    cardinalPermit = new PermitDB(cardinalPerson);
    cardinalVehicle = new VehicleDB();

}


    /**
     * Tests that need to call the Lot DB below
     *
     */
     @Test
    public void addAndDeleteLotTest() {


         try {
             cardinalLot.insertLot("testLot", 101, "Open");
             assertEquals("Lot Name: testLot | Capacity: 101 | Status: Open\n", cardinalLot.searchLotTable("testLot"));
         } catch (SQLException e) {
             System.out.println("Lot add test fail");
         }

         try {
             cardinalLot.deleteLotEntry("testLot");
             assertEquals("Empty", cardinalLot.searchLotTable("testLot"));
         } catch (SQLException e) {
             System.out.println("Lot delete test fail");
         }
     }





     //end lot tests--------------------------------------------------------------------


    /**
     * Tests that need to call the people DB below
     *
     */
    @Test
    public void addAndDeletePeopleTest() {


        try {
            cardinalPerson.insertPerson("testID", "ZeroCool", "TestPerson");
            assertEquals("TestPerson", cardinalPerson.searchPersonName("testID"));
        } catch (SQLException e) {
            System.out.println("Add person test fail");
        }

        try {
            cardinalPerson.deletePersonEntry("testID");
            assertEquals( null, cardinalPerson.searchPersonName("testID"));
        } catch (SQLException e) {
            System.out.println("Delete Person test fail");
        }
    }




    //end people tests-----------------------------------------------------------------------------


    /**
     * Tests that need to call the permit DB below
     *
     * use the DB reference     cardinalPermit
     */

   //@Test   // add after tests are written to make this section run
    public void PermitTests() {



    }



    // end permit tests----------------------------------------------------------------------



    /**
     * Tests that need to call the Vehicle DB below
     *
     * use the DB reference     cardinalVehicle
     */
    //@Test   // add after tests are written to make this section run
    public void VehicleTests() {




    }


    //end vehicle tests ----------------------------------------------------------------------






}// end test file

