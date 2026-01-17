import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;

public class BaseTest {
    protected final WebDriver driver;

    public BaseTest(WebDriver driver) {
        this.driver = driver;
    }

    @AfterClass
    private void closePage() {
        this.driver.quit();
    }
}
