package src;
import org.junit.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import static junit.framework.TestCase.*;

public class LotDBTest{
    //Arrange
    LotDB lotDB = new LotDB();

    @Test
    public void lotCreationTest(){
        try{
            lotDB.createLotTable();
        } catch (SQLException e){
            fail("createLotTable failed");
        }
    }

    @Test
    public void getLotEntriesTest(){
        ResultSet rs = null;
        try {
            rs = lotDB.getTotalLotEntries();
        } catch (SQLException e) {
            fail("getLotEntries failed");
        }
        assertNotNull(rs);
    }

    @Test
    public void insertLotTest(){
        try {
            lotDB.insertLot("Lot Test",100, 100, 100, "working", 300);
            lotDB.deleteLotEntry("Lot Test");
        } catch (SQLException e) {
            fail("insertLotTest failed");
        }
    }

    @Test
    public void deleteLotTest(){
        try {
            lotDB.insertLot("Lot Test",100, 100, 100, "working", 300);
            lotDB.deleteLotEntry("Lot Test");
        } catch (SQLException e) {
            fail("deleteLotTest failed");

        }
    }

    @Test
    public void getLotCapacityTest(){
        ResultSet rs = null;
        try {
            rs = lotDB.getLotCapacityInfo();
        } catch (SQLException e) {
            fail("getLotCapacityInfo failed");
        }
        assertNotNull(rs);
    }

    @Test
    public void getNamesTest(){
        ResultSet rs = null;
        try {
            rs = lotDB.getLotNames();
        } catch (SQLException e) {
            fail("getLotNames failed");
        }
        assertNotNull(rs);
    }

    @Test
    public void createLotPermitTable(){
        try {
            lotDB.createLotPermitTable();
        } catch (SQLException e) {
            fail("createLotPermitTable failed");
        }
    }

    @After
    public void dropTable(){
        try {
            lotDB.dropLotTable();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}