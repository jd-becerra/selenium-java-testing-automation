package pages;

import components.ProfileBadgesSection;
import components.ProfileHistorySection;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import utils.ShadowDOMUtils;

import java.time.Duration;
import java.util.List;
import java.util.Objects;

public class ProfilePage extends AbstractPage{
    private static final String URL = "https://next.telescope.epam.com/heroes/profile";
    private SearchContext root;
    private final ShadowDOMUtils shadowUtils = new ShadowDOMUtils();

    // Locators
    private final By rootLocator = By.cssSelector("._remoteWidgetPage_eorqx_1");
    private final By profileButtonsLocator = By.cssSelector(".Profile_buttonsRow__rlMFo");

    public ProfilePage(WebDriver driver) {
        super(driver, URL);
    }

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

    public ProfileBadgesSection goToBadgeSection() {
        WebElement badgesButton = getProfileButton("Badges");
        badgesButton.click();

        return new ProfileBadgesSection(driver, root);
    }

    public ProfileHistorySection goToHistorySection() {
        WebElement badgesButton = getProfileButton("History");
        badgesButton.click();

        return new ProfileHistorySection(driver, root);
    }
}
