package src;
import org.junit.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import static junit.framework.TestCase.*;

public class DashTabTest{

    private static DashboardTab dashTab;
    private static PermitDB permitDB;
    private static ViolationDB violationDB;
    @BeforeClass
    public static void before(){
        permitDB = new PermitDB();
        violationDB = new ViolationDB();
        dashTab = new DashboardTab(permitDB, violationDB);

    }

    @Test
    public void dashTabShowing(){
        dashTab.setVisible(true);
        assertTrue(dashTab.isVisible());
    }

    @Test
    public void testUpdateTable(){
        assertTrue(dashTab.updateTables());
    }

    @Test
    public void testUpdateChart(){
        assertTrue(dashTab.updateChart());
    }

    @AfterClass
    public static void after(){
        permitDB = null;
        violationDB = null;
        dashTab = null;
    }
}