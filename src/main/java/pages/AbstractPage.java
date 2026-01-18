package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base class for all Page Objects in this task.
 *
 * Handles basic loading page functionality.
 *
 * Child classes must implement {@link #waitForPageToLoad()}
 *      to define the conditions to meet before interacting with the page.
 */
public abstract class AbstractPage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected static final int TIMEOUT_SECONDS = 30;
    private final String url;

    /**
     * Constructor
     *
     * @param driver WebDriver instance (can be any kind of WebDriver)
     * @param url Page URL
     */
    public AbstractPage(WebDriver driver, String url) {
        this.driver = driver;
        this.url = url;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT_SECONDS));
    }

    /**
     * Open URL and wait for specific loading conditions to be met.
     */
    public void open() {
        driver.get(url);
        waitForPageToLoad();
    }

    /**
     * Must be implemented by children classes so that the page
     * can only be used if defined conditions are met.
     */
    protected abstract void waitForPageToLoad();
}
