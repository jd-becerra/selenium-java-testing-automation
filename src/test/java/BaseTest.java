import config.ConfigReader;
import driver.DriverFactory;
import driver.DriverManager;
import listeners.TestListener;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

/**
 * Base Taste class to initialize and close WebDriver for all tests
 */
// TODO: Uncomment this line to implement screenshot listener
// @Listeners(TestListener.class)
public class BaseTest {
    @Parameters("browser")
    @BeforeMethod
    public void setup(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);
        DriverManager.setDriver(driver);
        driver.manage().window().maximize();
        driver.get(ConfigReader.get("base.url"));
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
