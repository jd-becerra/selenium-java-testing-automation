package pages;

import config.ConfigReader;
import driver.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Log;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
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

    protected WebElement find(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected void actionsClick(By locator) {
        WebElement el = find(locator);

        new Actions(driver)
            .scrollToElement(el)
            .moveToElement(el)
            .click()
            .perform();
    }

    protected void scrollTo(By locator) {
        WebElement el = find(locator);
        new Actions(driver)
            .scrollToElement(el)
            .perform();

        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected String getClipboardText() {
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            return (String) clipboard.getData(DataFlavor.stringFlavor);
        } catch (Exception e) {
            Log.error("Could not retrieve clipboard content.");
            throw new RuntimeException("Failed to read clipboard contents", e);
        }
    }
}
