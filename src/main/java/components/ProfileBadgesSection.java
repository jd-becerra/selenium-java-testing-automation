package components;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import utils.ShadowDOMUtils;

import java.util.List;

/**
 * Component class that models the badges section within a user profile.
 *
 * This class provides functionality for retrieving available badges,
 * selecting a badge, liking it, and reading the current like count.
 */
public class ProfileBadgesSection {
    private final WebDriver driver;
    private final SearchContext root;
    private final ShadowDOMUtils shadowUtils = new ShadowDOMUtils();

    // Locators
    private final By badgesLocator = By.cssSelector(".CategorizedBadges_active__aGwhI");

    /**
     * Creates a new ProfileBadgesSection component.
     *
     * @param driver WebDriver instance used for interactions
     * @param root   the shadow root or parent SearchContext of this section
     */
    public ProfileBadgesSection(WebDriver driver, SearchContext root) {
        this.driver = driver;
        this.root = root;
    }

    /**
     * Retrieves all available badges currently displayed in the profile.
     *
     * @return a list of badge elements of type {@link WebElement}
     */
    public List<WebElement> getAvailableBadges() {
        return shadowUtils.waitForShadowElements(
            root,
            badgesLocator
        );
    }

    /**
     * Selects a badge and returns its associated like button.
     *
     * After clicking the badge, the method locates the corresponding
     * like button so it can be reused in subsequent actions.
     *
     * @param badge badge element to select
     * @return the like button associated with the selected badge
     */
    public WebElement selectBadge(WebElement badge) {
        new Actions(driver)
            .moveToElement(badge)
            .click()
            .perform();

        // NOTE: It seems the only way to locate this is to combine
        // multiple classes
        By likeButtonLocator = By.cssSelector("button.uui-button-box.uui-enabled.-clickable.svu-ef.uui-icon_button.uui-color-primary.jvnTri");

        // There might be multiple buttons for liking.
        // For simplicity, we will use the first one available
        List<WebElement> buttons = shadowUtils.waitForShadowElements(
            root,
            likeButtonLocator
        );

        return buttons.getFirst();
    }

    /**
     * Clicks on the provided like button.
     *
     * @param button like button element
     */
    public void clickOnLikeButton(WebElement button) {
        new Actions(driver)
            .moveToElement(button)
            .click()
            .perform();
    }

    /**
     * Likes a badge and returns the updated like count.
     *
     * @param button like button associated with the badge
     * @return the number of likes after clicking the button
     */
    public int likeBadge(WebElement button) {
        clickOnLikeButton(button);

        // A like counter should now exist
        List<WebElement> likeCounters = shadowUtils.waitForShadowElements(
            root,
            By.cssSelector(".LikeButton_likesCount__O55Cv")
        );

        return getLikeCount(likeCounters.getFirst());
    }

    /**
     * Retrieves the like count or returns zero if no likes are present.
     *
     * @param button like button associated with the badge
     * @return current like count, or zero if none exists
     */
    public int getLikeCountOrZero(WebElement button) {
        // A like counter might not exist if no one has liked the badge
        List<WebElement> likeCounters = shadowUtils.waitForShadowElementsOrEmpty(
            root,
            By.cssSelector(".LikeButton_likesCount__O55Cv")
        );

        if (likeCounters.isEmpty())
            return 0;

        return getLikeCount(likeCounters.getFirst());
    }


    /**
     * Parses and returns the numeric value of a like counter element.
     *
     * @param countElement element containing the like count text
     * @return parsed like count, or zero if the text is empty
     */
    public int getLikeCount(WebElement countElement) {
        String text = countElement.getText().trim();
        return text.isEmpty() ? 0 : Integer.parseInt(text);
    }
}
