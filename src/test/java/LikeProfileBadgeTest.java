import components.ProfileBadgesSection;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProfilePage;

import java.util.List;
import java.util.Random;

public class LikeProfileBadgeTest extends BaseTest{

    public LikeProfileBadgeTest() {
        super(new ChromeDriver());
    }

    @Test
    public void test() {
        ProfilePage page = new ProfilePage(driver);
        Assert.assertNotNull(page);

        page.open();

        ProfileBadgesSection badgesSection = page.goToBadgeSection();
        Assert.assertNotNull(badgesSection);

        List<WebElement> availableBadges = badgesSection.getAvailableBadges();
        Assert.assertNotNull(availableBadges);
        // List must not be empty
        Assert.assertNotEquals(availableBadges.size(), 0);

        // Select a random badge
        Random r = new Random();
        WebElement badgeButton = badgesSection.selectBadge(
            availableBadges.get(
                r.nextInt(availableBadges.size())
            )
        );
        int initialLikeCount = badgesSection.getLikeCountOrZero(badgeButton);
        int newLikeCount = badgesSection.likeBadge(badgeButton);
        Assert.assertNotEquals(initialLikeCount, newLikeCount);

        // Cleanup: click on like button again to remove like.
        badgesSection.clickOnLikeButton(badgeButton);
    }
}
