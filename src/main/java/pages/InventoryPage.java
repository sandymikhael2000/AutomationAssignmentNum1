package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    private final WebDriver driver;
    private final By titleMessage= By.className("app_logo");
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }


    public String getTest() {

        return driver.findElement(titleMessage).getText();
    }

    public boolean isCartIconDisplayed() {
        return driver.findElement(By.className("shopping_cart_link")).isDisplayed();
    }

    public int getProductCount() {
        return driver.findElements(By.className("inventory_item")).size();
    }



}