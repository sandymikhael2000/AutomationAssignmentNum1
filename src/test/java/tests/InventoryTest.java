package tests;
import base.BaseTest;
import org.json.JSONObject;
import org.testng.annotations.Test;
import utils.DataDriven;
import static org.testng.Assert.*;
import static org.testng.Assert.assertTrue;

public class InventoryTest extends BaseTest {
    @Test(priority = 1)
    public void verifySuccessfulLogin() {
        JSONObject userData = DataDriven.jsonReaderMethod("D:\\AutomationAssignmentNum1\\resources\\TestData.json");
        loginPage.enterUsername(userData.getJSONObject("validCredentials").getString("username"));
        loginPage.enterPassword(userData.getJSONObject("validCredentials").getString("password"));
        loginPage.clickLogin();
        assertTrue(loginPage.isAtInventoryPage(),"https://www.saucedemo.com/inventory.html");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        assertEquals( inventoryPage.getTest(), "Swag Labs", "Error title");
        assertTrue(inventoryPage.isCartIconDisplayed(), "Cart icon should be visible.");
        assertEquals(inventoryPage.getProductCount(), 6, "Expected product count should be 6");
}
}


