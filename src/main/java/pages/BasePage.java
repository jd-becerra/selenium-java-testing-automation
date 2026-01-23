package pages;

import config.ConfigReader;
import driver.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base class for all Page Objects in this task.
 *
 * Handles basic loading page functionality.
 */
public class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    /**
     * Constructor: initializes driver and wait parameters, and
     * then initializes elements in page.
     */
    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(
                Integer.parseInt(ConfigReader.get("wait.timeout"))
            )
        );
        PageFactory.initElements(driver, this);
    }
}
