package pages;

import components.GiveBadgeSection;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page object that models the Heroes home page.
 *
 * This is the initial page opened when entering the Heroes section.
 * It provides access to core features such as opening the Give Badge
 * section and interacting with elements rendered on the page.
 */
public class HomePage extends AbstractPage{
    private static final String URL = "https://next.telescope.epam.com/heroes";
    private SearchContext root;

    // Locators
    private final By giveBadgeButtonLocator = By.cssSelector("button.uui-badge");
    private final By rootLocator = By.cssSelector("._remoteWidgetPage_eorqx_1");

    /**
     * Creates a new HomePage instance and navigates to the Heroes URL.
     *
     * @param driver WebDriver instance used for browser interactions
     */
    public HomePage(WebDriver driver) {
        super(driver, URL);
    }

    /**
     * Waits for the page to fully load and initializes the shadow root.
     *
     * The page is considered loaded when the expected URL is reached
     * and the main shadow DOM container becomes visible.
     */
    @Override
    protected void waitForPageToLoad() {
        wait.until(ExpectedConditions.urlContains("/heroes/?suggestednews=true"));

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(rootLocator)
        );
        this.root = driver.findElement(rootLocator).getShadowRoot();
    }


    /**
     * Opens the Give Badge section from the home page.
     *
     * @return a {@link GiveBadgeSection} component representing the opened section
     */
    public GiveBadgeSection openGiveBadgeSection() {
        WebElement openButton = root.findElement(giveBadgeButtonLocator);
        wait.until(ExpectedConditions.elementToBeClickable(openButton));
        openButton.click();

        return new GiveBadgeSection(driver, root);
    }
}