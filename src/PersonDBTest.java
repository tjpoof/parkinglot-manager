package src;
import org.junit.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import static junit.framework.TestCase.*;

public class PersonDBTest{
    //Arrange
    private static PersonDB personDB;
    @BeforeClass
    public static void setUp(){
        personDB = new PersonDB();
    }

    @After
    public void cleanUp(){
        try {
           personDB.deletePersonEntry("1001");
        } catch (SQLException e) {
            System.out.println("!");
        }
    }

    @Test
    public void createPersonTable(){
        try {
            personDB.createPersonTable();
        } catch (SQLException e) {
            fail("createPersonTable failed");
        }
    }

    @Test
    public void insertPersonEntry(){
        try {
            personDB.insertPerson("1001", "123456", "James Test");
        } catch (SQLException e) {
            fail("insertPersonTable failed");
        }
    }

    @Test
    public void deletePersonEntry(){
        try {
            personDB.insertPerson("1001", "123456", "James Test");
            personDB.deletePersonEntry("1001");
        } catch (SQLException e) {
            fail("deletePersonEntry failed");
        }
    }

    @Test
    public void searchPersonName(){
        String str = null;
        try {
            personDB.insertPerson("1001", "123456", "James Test");
            str = personDB.searchPersonName("1001");
        } catch (SQLException e) {
            fail("searchPersonName failed");
        }
        assertEquals("James Test", str);
    }

    @Test
    public void getPeople() {
        ResultSet str = null;
        try {
            personDB.insertPerson("1001", "123456", "James Test");
            str = personDB.getPeople();
        } catch (SQLException e) {
            fail("getPeople failed");
        }
        assertNotNull(str);
    }

    @Test
    public void getPeopleSearch() {
        ResultSet str = null;
        try {
            personDB.insertPerson("1001", "123456", "James Test");
            str = personDB.getPeople();
        } catch (SQLException e) {
            fail("getPeopleSearch failed");
        }
        assertNotNull(str);
    }
}