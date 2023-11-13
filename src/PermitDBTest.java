package src;
import org.junit.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import static junit.framework.TestCase.*;

public class PermitDBTest{
    //Arrange
    private static PersonDB personDB;
    private static PermitDB permitDB;
    @BeforeClass
    public static void setUp(){
        personDB = new PersonDB();
        permitDB = new PermitDB(personDB);
    }
    @After
    public void cleanUp(){
        try {
            permitDB.removePermitEntry("James Test", "1001");
        } catch (SQLException e) {
            System.out.println("!");
        }
    }

    @Test
    public void permitTableCreateTest(){
        try {
            permitDB.createPermitTable();
        } catch (SQLException e) {
            fail("createPermitTable failed");
        }
    }

    @Test
    public void insertPermitTableTest(){
        try {
            permitDB.removePermitEntry("James Test", "1001");
            permitDB.insertPermit("James Test", "1001", "Student", null);
        } catch (SQLException e) {
            fail("insertPermit failed");
        }
    }

    @Test
    public void removePersonFromPermitTable(){
        try {
            permitDB.removePermitForPerson("1001");
        } catch (SQLException e) {
            fail("removePersonFromPermit failed");
        }
    }

    @Test           
    public void removePersonEntry(){
        try {
            permitDB.insertPermit("James Test", "1001", "Student", "00/00/0000");
            permitDB.removePermitEntry("James Test", "1001");
        } catch (SQLException e) {
             fail("removePersonEntry failed");
                                                                                            
        }
    }

    @Test
    public void setPermitTypeTest(){
        try {
            permitDB.insertPermit("James Test", "1001", "Student", "00/00/0000");
            permitDB.setPermitType("1001", "Visitor");
        } catch (SQLException e) {
            fail("setPermitType failed");
        }
    }

    @Test
    public void setPermitExpiration(){
        try {
            permitDB.insertPermit("James Test", "1001", "Student", "00/00/0000");
            permitDB.setPermitExpiration("1001", "0000");
        } catch (SQLException e) {
            fail("setPermitExpiration failed");
        }
    }

    @Test
    public void setPermitID(){
        try {
            //permitDB.insertPermit("James Test", "1001", "Student", "00/00/0000");
            permitDB.setPermitID("James Test", "1001", "1002");
        } catch (SQLException e) {
            fail("setPermitID failed");
        }
    }

    @Test
    public void getPermitSearch(){
        try {
            //permitDB.insertPermit("James Test", "1001", "Student", "0000");
            permitDB.setPermitID("James Test", "1001", "1002");
        } catch (SQLException e) {
            fail("setPermitID failed");
        }
    }

    @Test
    public void getPermits(){
        ResultSet rs = null;
        try {
            permitDB.insertPermit("James Test", "1001", "Student", "00/00/0000");
            rs = permitDB.getPermits();
        } catch (SQLException e) {
            fail("setPermitID failed");
        }
        assertNotNull(rs);
    }

    @Test
    public void createIDNumberTable(){
        try {
            permitDB.createIdNumberTable();
        } catch (SQLException e) {
            fail("createIDNumberTable failed");
        }
    }

    @Test
    public void getIdNumber(){
        try {
            int i = permitDB.getIdNumber();
        } catch (SQLException e) {
            fail("createIDNumberTable failed");
        }
    }

    @Test
    public void checkId(){
        try {
            int i = permitDB.checkId();
        } catch (SQLException e) {
            fail("createIDNumberTable failed");
        }
    }
}