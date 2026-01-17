package pages;

import components.GiveBadgeSection;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Home Page is the initial page opened when entering the Heroes section.
 * This page allows to:
 *      - Open a section to give badges to other members.
 *      - Filter badges shown on this page.
 */
public class HomePage extends AbstractPage{
    private static final String URL = "https://next.telescope.epam.com/heroes";
    private SearchContext root;

    // Locators
    private final By giveBadgeButtonLocator = By.cssSelector("button.uui-badge");
    private final By rootLocator = By.cssSelector("._remoteWidgetPage_eorqx_1");

    public HomePage(WebDriver driver) {
        super(driver, URL);
    }

    @Override
    protected void waitForPageToLoad() {
        wait.until(ExpectedConditions.urlContains("/heroes/?suggestednews=true"));

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(rootLocator)
        );
        this.root = driver.findElement(rootLocator).getShadowRoot();
    }

    /**
     *
     * @return Badge section opened when clicking button
     */
    public GiveBadgeSection openGiveBadgeSection() {
        WebElement openButton = root.findElement(giveBadgeButtonLocator);
        wait.until(ExpectedConditions.elementToBeClickable(openButton));
        openButton.click();

        return new GiveBadgeSection(driver, root);
    }
}