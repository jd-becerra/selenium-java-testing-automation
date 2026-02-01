package services;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Utility class providing common UI interaction helpers.
 *
 * This class wraps WebDriver actions and explicit waits
 * to simplify reliable element interaction and scrolling.
 */
public class UiActions {
    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Creates a new UI actions helper.
     *
     * @param driver WebDriver instance used for browser interactions
     * @param wait   WebDriverWait instance used for explicit waits
     */
    public UiActions(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    /**
     * Wait until an element is present and return it.
     *
     * @param locator {@link By} object to find element
     * @return {@link WebElement} found
     */
    public WebElement find(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Use {@link Actions} to focus on an element and click on it (useful when .click() method
     * doesn't work as expected)
     *
     * @param locator {@link By} object to find element
     */
    public void actionsClick(By locator) {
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
    public void scrollTo(By locator) {
        WebElement el = find(locator);
        new Actions(driver)
            .scrollToElement(el)
            .perform();

        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

}
