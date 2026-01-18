import components.GiveBadgeSection;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

/**
 * Test: Enter main page and complete form to give a badge to an EPAM member.
 * Preconditions:
 *      - Chrome Browser available in device.
 *      - Device is logged into an EPAM account.
 * Flow:
 *      1. Enter home page.
 *      2. Enter "Give Badge" form.
 *      3. Select a badge (for simplicity, the first one available)
 *      4. Enter member's name.
 *      5. Enter a comment.
 *      6. Submit badge to send it to member.
 */
public class GiveBadgeTest extends BaseTest{
    public GiveBadgeTest() {
        super(new ChromeDriver());
    }

    @Test
    public void test() {
        HomePage page = new HomePage(driver);
        Assert.assertNotNull(page);

        page.open();

        GiveBadgeSection badgeSection = page.openGiveBadgeSection();
        Assert.assertNotNull(badgeSection);

        badgeSection.selectFirstBadgeFound();
        badgeSection.addPerson("Yareli Macias");
        badgeSection.enterComment("This is a test for the course 'Automation Testing in Java', Module 09 - Selenium WebDriver");

        // This line submits the badge, use sparingly:
        // badgeSection.submitBadge();
    }
}
