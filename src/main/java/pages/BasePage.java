package pages;

import services.ConfigReader;
import driver.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import services.UiActions;
import utils.BrowserUtil;

import java.time.Duration;

/**
 * Base class for all Page Objects in this task.
 *
 * Handles basic loading page functionality.
 */
public class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final UiActions ui;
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
        this.ui = new UiActions(driver, wait);
        this.tabId = BrowserUtil.getCurrentTab();
    }

    /**
     *
     * @return Tab Identifier assigned to the page.
     */
    public String getTabId() {
        return this.tabId;
    }

}
