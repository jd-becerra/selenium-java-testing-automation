package components;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import utils.ShadowDOMUtils;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

public class ProfileBadgesSection {
    private final WebDriver driver;
    private final SearchContext root;
    private final ShadowDOMUtils shadowUtils = new ShadowDOMUtils();

    // Locators
    private final By badgesLocator = By.cssSelector(".CategorizedBadges_active__aGwhI");

    public ProfileBadgesSection(WebDriver driver, SearchContext root) {
        this.driver = driver;
        this.root = root;
    }

    public List<WebElement> getAvailableBadges() {
        return shadowUtils.waitForShadowElements(
            root,
            badgesLocator
        );
    }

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

    public void clickOnLikeButton(WebElement button) {
        new Actions(driver)
            .moveToElement(button)
            .click()
            .perform();
    }

    public int likeBadge(WebElement button) {
        clickOnLikeButton(button);

        // A like counter should now exist
        List<WebElement> likeCounters = shadowUtils.waitForShadowElements(
            root,
            By.cssSelector(".LikeButton_likesCount__O55Cv")
        );

        return getLikeCount(likeCounters.getFirst());
    }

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

    public int getLikeCount(WebElement countElement) {
        String text = countElement.getText().trim();
        return text.isEmpty() ? 0 : Integer.parseInt(text);
    }
}
