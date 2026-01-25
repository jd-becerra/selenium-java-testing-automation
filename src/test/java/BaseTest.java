import config.ConfigReader;
import driver.DriverFactory;
import driver.DriverManager;
import listeners.TestListener;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.BasePage;
import utils.ClipboardUtil;

/**
 * Base Taste class to initialize and close WebDriver for all tests
 */
// NOTE: Uncomment this line to implement screenshot listener
// @Listeners(TestListener.class)
public class BaseTest {
    private final String url;

    public BaseTest() {
        this.url = ConfigReader.get("base.url");
    }

    public BaseTest(String url) {
        this.url = url;
    }

    @Parameters("browser")
    @BeforeMethod(alwaysRun = true)
    public void setup(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);
        DriverManager.setDriver(driver);
        driver.manage().window().maximize();

        // To ensure we don't have any previous content on Clipboard, we clear it before using it
        ClipboardUtil.clearClipboard();

        driver.get(url);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }

    protected void assertValidEmail(String email) {
        Assert.assertFalse(
            email.isEmpty(),
            "Email address should not be empty"
        );
        Assert.assertTrue(
            email.contains("mail.com"),
            "Email address should end on 'mail.com'"
        );
    }
}
