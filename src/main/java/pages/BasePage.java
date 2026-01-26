package pages;

import config.ConfigReader;
import driver.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.BrowserUtil;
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
    private final String tabId;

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
        this.tabId = BrowserUtil.getCurrentTab();
    }

    /**
     *
     * @return Tab Id assigned to the page.
     */
    public String getTabId() {
        return this.tabId;
    }

    /**
     * Wait until an element is present and return it.
     *
     * @param locator {@link By} object to find element
     * @return {@link WebElement} found
     */
    protected WebElement find(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Use {@link Actions} to focus on an element and click on it (useful when .click() method
     * doesn't work as expected)
     *
     * @param locator {@link By} object to find element
     */
    protected void actionsClick(By locator) {
        WebElement el = find(locator);

        new Actions(driver)
            .scrollToElement(el)
            .moveToElement(el)
            .click()
            .perform();
    }

    /**
     * Use {@link Actions} to scroll to an element.
     *
     * @param locator {@link By} object to find element
     */
    protected void scrollTo(By locator) {
        WebElement el = find(locator);
        new Actions(driver)
            .scrollToElement(el)
            .perform();

        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

}
