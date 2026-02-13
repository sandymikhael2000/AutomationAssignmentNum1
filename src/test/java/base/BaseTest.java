package base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import pages.InventoryPage;
import pages.LoginPage;
import utils.DataDriven;


public class BaseTest {
    private WebDriver driver;
    protected LoginPage loginPage;
    protected  InventoryPage inventoryPage;
    @BeforeClass
    public void setup() {
        driver = new EdgeDriver();
        driver.get("https://www.saucedemo.com");
        loginPage = new LoginPage(driver);
      inventoryPage = new InventoryPage(driver);

        driver.manage().window().maximize();

    }
    public DataDriven.WindowManager getWindowManger()
    {
        return new DataDriven.WindowManager(driver);
    }


    @AfterClass
    public void teardown() {
        {
            driver.quit();
        }
    }
    }



