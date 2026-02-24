package tests;
import base.BaseTest;
import org.json.JSONObject;
import org.testng.annotations.Test;
import utils.DataDriven;
import static org.testng.Assert.*;
public class LoginTest extends BaseTest {



    @Test (priority = 1)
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
       // getWindowManger().goBack();
    }

    @Test(priority = 2)
    public void verifyInvalidLogin() {
        JSONObject userData = DataDriven.jsonReaderMethod("D:\\AutomationAssignmentNum1\\resources\\TestData.json");
        loginPage.enterUsername(userData.getJSONObject("invalidCredentials").getString("username"));
        loginPage.enterPassword(userData.getJSONObject("invalidCredentials").getString("password"));
        loginPage.clickLogin();
       assertEquals(loginPage.invalidClickLogin(), "Epic sadface: Username and password do not match any user in this service");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


    @Test(priority = 3)
    public void verifyInvalidLoginWithoutPassword() {
        getWindowManger().goBack();

        getWindowManger().goForward();
        JSONObject userData = DataDriven.jsonReaderMethod("D:\\AutomationAssignmentNum1\\resources\\TestData.json");
        loginPage.enterUsername(userData.getJSONObject("validCredentials").getString("username"));
        loginPage.enterUsername(userData.getJSONObject("invalidCredentialsWithoutPassword").getString("password"));
        loginPage.clickLogin();
        assertEquals(loginPage.invalidClickLogin(), "Epic sadface: Password is required");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    }


