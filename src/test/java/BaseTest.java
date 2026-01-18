import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;

/**
 * Base Taste class to initialize and close WebDriver for all tests
 */
public class BaseTest {
    protected final WebDriver driver;

    /**
     *
     * @param driver Generic WebDriver to be used by child classes
     */
    public BaseTest(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Quit WebDriver when test is finished
     */
    @AfterTest
    private void closePage() {
        this.driver.quit();
    }
}
