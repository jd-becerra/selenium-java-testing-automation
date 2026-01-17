import components.GiveBadgeSection;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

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
