package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private final WebDriver driver;
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage=By.tagName("h3");

    public void enterUsername(String username) {
        WebElement usernameElem = driver.findElement(usernameField);
        usernameElem.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement passwordElem = driver.findElement(passwordField);
        passwordElem.sendKeys(password);
    }

    public InventoryPage clickLogin() {

        driver.findElement(loginButton).click();
        return new InventoryPage(driver);

    }

    public String invalidClickLogin() {
        return driver.findElement(errorMessage).getText();
    }




    public boolean isAtInventoryPage() {
        return driver.getCurrentUrl().contains("inventory.html");
    }
}