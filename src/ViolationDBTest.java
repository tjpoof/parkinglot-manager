package src;
import org.junit.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import static junit.framework.TestCase.*;

public class ViolationDBTest{
    //Arrange
    private static ViolationDB violationDB;
    @BeforeClass
    public static void setUp(){
        violationDB = new ViolationDB();
    }
    @After
    public void cleanUp(){

    }

    @Test
    public void createViolationTable(){
        try {
            violationDB.createViolationTable();
        } catch (SQLException e) {
            fail("createViolationTable failed");
        }
    }

    @Test
    public void addViolation(){
        try {
            violationDB.addViolation("1001", "test", "00/00/0000", "Lot Test");
        } catch (SQLException e) {
            fail("addViolation failed");
        }
    }

    @Test
    public void deleteViolation(){
        try {
            violationDB.deleteViolation("1001");
        } catch (SQLException e) {
            fail("deleteViolation failed");
        }
    }

    @Test
    public void displayViolatioNTable(){
        try {
            violationDB.displayViolationTable();
        } catch (SQLException e) {
            fail("displayViolationTable failed");
        }
    }

    @Test
    public void getViolationsByReceny(){
        ResultSet rs = null;
        try {
            rs = violationDB.getViolationsByRecency();
        } catch (SQLException e) {
            fail("getViolationsRecent failed");
        }
        assertNotNull(rs);
    }

}