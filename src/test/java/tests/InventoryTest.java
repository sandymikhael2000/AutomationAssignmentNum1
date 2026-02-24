package tests;

import base.BaseTest;
import org.json.JSONObject;
import org.testng.annotations.Test;
import utils.DataDriven;

import static org.testng.Assert.*;

public class InventoryTest extends BaseTest {

    @Test(priority = 1)
    public void verifySuccessfulLogin() {

        JSONObject userData = DataDriven.jsonReaderMethod(
                "D:\\AutomationAssignmentNum1\\resources\\TestData.json"
        );

        loginPage.enterUsername(
                userData.getJSONObject("validCredentials").getString("username")
        );
        loginPage.enterPassword(
                userData.getJSONObject("validCredentials").getString("password")
        );
        loginPage.clickLogin();

        assertTrue(inventoryPage.isAtInventoryPage(),
                "User is not redirected to inventory page");

        assertEquals(inventoryPage.getTitleText(),
                "Swag Labs", "Wrong page title");

        assertTrue(inventoryPage.isCartIconDisplayed(),
                "Cart icon should be visible");

        assertEquals(inventoryPage.getProductCount(),
                6, "Product count should be 6");
    }
    @Test(priority = 2)
    public void verifyAllSocialLinks() {


        inventoryPage.clickOnLinkedIn();
        getWindowManger().switchToNewTab();
        assertTrue(inventoryPage.isLinkedInUrlOpened(),
                "LinkedIn URL does not contain linkedin");
        getWindowManger().closeCurrentTabAndSwitchBack();

        inventoryPage.clickOnFacebook();
        getWindowManger().switchToNewTab();
        assertTrue(inventoryPage.isFacebookUrlOpened(),
                "Facebook URL does not contain facebook");
        getWindowManger().closeCurrentTabAndSwitchBack();

        inventoryPage.clickOnTwitter();
        getWindowManger().switchToNewTab();
        assertTrue(inventoryPage.isTwitterUrlOpened(),
                "Twitter URL does not contain x.com");
        getWindowManger().closeCurrentTabAndSwitchBack();

    }

            @Test (priority = 3)
            public void verifyCartIsEmpty() {
                inventoryPage.openCart();
                assertEquals(inventoryPage.getCartItemsCount(), 0,
                        "Cart is not empty");
getWindowManger().goBack();
    }



    @Test (priority = 4 )
    public void addSpecificProduct()
    {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        inventoryPage.addBackpack();
        inventoryPage.addBoltTShirt();
        inventoryPage.addOnesie();
        inventoryPage.openCart();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        assertTrue(inventoryPage.isProductInCart("Sauce Labs Backpack"),
                "Backpack not found in cart");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        assertTrue(inventoryPage.isProductInCart("Sauce Labs Bolt T-Shirt"),
                "Bolt T-Shirt not found in cart");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        assertTrue(inventoryPage.isProductInCart("Sauce Labs Onesie"),
                "Onesie not found in cart");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Test (priority = 4)
    public void removeOneProductAndVerifyButtons()
    {
        inventoryPage.removeBoltTShirt();
        inventoryPage.clickContinueShopping();

        assertEquals(inventoryPage.getBoltTShirtButtonText(), "Add to cart",
                "Bolt T-Shirt button should show 'Add to cart'");
        assertEquals(inventoryPage.getBackpackButtonText(), "Remove",
                "Backpack button should still show 'Remove'");
        assertEquals(inventoryPage.getOnesieButtonText(), "Remove",
                "Onesie button should still show 'Remove'");
    }
    }


