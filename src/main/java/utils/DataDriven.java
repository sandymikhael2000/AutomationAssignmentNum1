package utils;
import org.json.JSONObject;
import org.openqa.selenium.WebDriver;
import java.nio.file.Files;
import java.nio.file.Paths;

public class DataDriven {
    public static JSONObject jsonReaderMethod(String filePath) {
        try {
            String content = new String(Files.readAllBytes(Paths.get(filePath)));
            return new JSONObject(content);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static class  WindowManager {
        private WebDriver driver;
        private WebDriver.Navigation navigate;

        public WindowManager(WebDriver driver) {
            this.driver = driver;
            navigate = driver.navigate();
        }


        public void goBack() {
            navigate.back();

        }
        public void goForward() {
            navigate.forward();

        }


        public void switchToNewTab() {

            String currentWindow = driver.getWindowHandle();

            for (String windowHandle : driver.getWindowHandles()) {
                if (!windowHandle.equals(currentWindow)) {
                    driver.switchTo().window(windowHandle);
                    break;
                }
            }
        }
        public void closeCurrentTabAndSwitchBack() {

            String mainWindow = driver.getWindowHandles().iterator().next();

            driver.close();

            driver.switchTo().window(mainWindow);
        }
    }
}