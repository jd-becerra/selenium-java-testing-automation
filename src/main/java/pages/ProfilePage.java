package pages;

import components.ProfileBadgesSection;
import components.ProfileHistorySection;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.ShadowDOMUtils;

import java.util.List;


/**
 * Page object that models the user profile page.
 *
 * This page provides access to profile-related sections such as
 * Badges and History, and handles navigation between them.
 */
public class ProfilePage extends AbstractPage {
    private static final String URL = "https://next.telescope.epam.com/heroes/profile";
    private SearchContext root;
    private final ShadowDOMUtils shadowUtils = new ShadowDOMUtils();

    // Locators
    private final By rootLocator = By.cssSelector("._remoteWidgetPage_eorqx_1");
    private final By profileButtonsLocator = By.cssSelector(".Profile_buttonsRow__rlMFo");

    /**
     * Creates a new ProfilePage instance and navigates to the profile URL.
     *
     * @param driver WebDriver instance used for browser interactions
     */
    public ProfilePage(WebDriver driver) {
        super(driver, URL);
    }

    /**
     * Waits for the profile page to load and initializes the shadow root.
     * <p>
     * The page is considered loaded when the expected URL is reached
     * and the main profile controls are visible.
     */
    @Override
    protected void waitForPageToLoad() {
        wait.until(ExpectedConditions.urlContains("heroes/profile/"));

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(rootLocator)
        );

        this.root = driver.findElement(rootLocator).getShadowRoot();

        // Check the page loaded accordingly by making
        // sure profile buttons were loaded.
        shadowUtils.waitForShadowElement(
            root,
            profileButtonsLocator
        );
    }

    /**
     * Retrieves a profile navigation button by its visible text.
     * <p>
     * Supported buttons are: Badges and History.
     *
     * @param buttonText text displayed on the button
     * @return the matching button, or null if not found
     * @throws IllegalArgumentException if the button text is not supported
     */
    public WebElement getProfileButton(String buttonText) {
        if (!buttonText.equals("Badges") && !buttonText.equals("History"))
            throw new IllegalArgumentException("Invalid button text");

        final By buttonLocator = By.cssSelector(".Profile_tabButton__QjyMj");

        List<WebElement> btns = root.findElements(buttonLocator);
        for (WebElement btn : btns) {
            if (btn.getText().contains(buttonText))
                return btn;
        }

        return null;
    }

    /**
     * Navigates to the Badges section of the profile.
     *
     * @return a {@link ProfileBadgesSection} component
     */
    public ProfileBadgesSection goToBadgeSection() {
        WebElement badgesButton = getProfileButton("Badges");
        badgesButton.click();

        return new ProfileBadgesSection(driver, root);
    }

    /**
     * Navigates to the History section of the profile.
     *
     * @return a {@link ProfileHistorySection} component
     */
    public ProfileHistorySection goToHistorySection() {
        WebElement badgesButton = getProfileButton("History");
        badgesButton.click();

        return new ProfileHistorySection(driver, root);
    }
}
