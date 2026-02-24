package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    private final WebDriver driver;

    private final By titleMessage = By.className("app_logo");
    private final By linkedInButton = By.xpath("//a[text()='LinkedIn']");
    private final By cartIcon = By.className("shopping_cart_link");
    private final By products = By.className("inventory_item");
    private final By facebookButton = By.xpath("//a[text()='Facebook']");
    private final By twitterButton = By.xpath("//a[text()='Twitter']");
    private final By cartItems = By.className("cart_item");
    private final By backpackAddBtn = By.id("add-to-cart-sauce-labs-backpack");
    private final By boltTShirtAddBtn = By.id("add-to-cart-sauce-labs-bolt-t-shirt");
    private final By onesieAddBtn = By.id("add-to-cart-sauce-labs-onesie");
    private final By removeBoltTShirtBtn = By.id("remove-sauce-labs-bolt-t-shirt");
    private final By continueShoppingBtn = By.id("continue-shopping");
    private final By backpackButton = By.id("remove-sauce-labs-backpack");
    private final By boltTShirtButton = By.id("add-to-cart-sauce-labs-bolt-t-shirt");
    private final By onesieButton = By.id("remove-sauce-labs-onesie");


    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitleText() {
        return driver.findElement(titleMessage).getText();
    }

    public boolean isCartIconDisplayed() {
        return driver.findElement(cartIcon).isDisplayed();
    }

    public int getProductCount() {
        return driver.findElements(products).size();
    }

    public void clickOnLinkedIn() {
        driver.findElement(linkedInButton).click();
    }

    public boolean isLinkedInUrlOpened() {
        return driver.getCurrentUrl().contains("linkedin");
    }

    public boolean isAtInventoryPage() {
        return driver.getCurrentUrl().contains("inventory.html");
    }

    public void clickOnFacebook() {
        driver.findElement(facebookButton).click();
    }

    public void clickOnTwitter() {
        driver.findElement(twitterButton).click();
    }

    public boolean isFacebookUrlOpened() {
        return driver.getCurrentUrl().contains("facebook");
    }

    public boolean isTwitterUrlOpened() {
        return driver.getCurrentUrl().contains("x.com");
    }


    public int getCartItemsCount() {
        return driver.findElements(cartItems).size();
    }

    public void openCart() {
        driver.findElement(cartIcon).click();
    }


    public void addBackpack() {
        driver.findElement(backpackAddBtn).click();
    }

    public void addBoltTShirt() {
        driver.findElement(boltTShirtAddBtn).click();
    }

    public void addOnesie() {
        driver.findElement(onesieAddBtn).click();
    }

    public boolean isProductInCart(String productName) {
        return driver.getPageSource().contains(productName);

    }
    public void removeBoltTShirt() {
        driver.findElement(removeBoltTShirtBtn).click();
    }

    public void clickContinueShopping() {
        driver.findElement(continueShoppingBtn).click();
    }
    public String getBackpackButtonText() {
        return driver.findElement(backpackButton).getText();
    }

    public String getBoltTShirtButtonText() {
        return driver.findElement(boltTShirtButton).getText();
    }

    public String getOnesieButtonText() {
        return driver.findElement(onesieButton).getText();
    }
}