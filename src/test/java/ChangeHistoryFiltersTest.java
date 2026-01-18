import components.ProfileBadgesSection;
import components.ProfileHistorySection;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProfilePage;

import java.time.Duration;
import java.util.List;
import java.util.Random;

/**
 * Test: Enter Profile History page and check that buttons to filter badges
 *      work accordingly.
 * Preconditions:
 *      - Chrome Browser available in device.
 *      - Device is logged into an EPAM account.
 * Flow:
 *      1. Enter "My Profile" page.
 *      2. Go to "History" section.
 *      3. For filters "All", "Received" and Given, do the following:
 *          - Click filter button.
 *          - Check that the section changes accordingly.
 *          - If filter is "All" or "Received", check that there are no empty badges
 *              (All members receive at least one badge when starting)
 */
public class ChangeHistoryFiltersTest extends BaseTest{
    public ChangeHistoryFiltersTest() {
        super(new ChromeDriver());
    }

    @Test
    public void test() {
        ProfilePage page = new ProfilePage(driver);
        Assert.assertNotNull(page);

        page.open();

        ProfileHistorySection historySection = page.goToHistorySection();
        Assert.assertNotNull(historySection);

        // Filter history by "All"
        WebElement allFilterButton = historySection.getFilterButton("All");
        Assert.assertEquals(allFilterButton.getText(), "All");
        allFilterButton.click();
        Assert.assertTrue(historySection.isFilterSelected("All"));
        Assert.assertFalse(historySection.getVisibleBadges().isEmpty());

        // Filter history by "Received"
        WebElement receivedFilterButton = historySection.getFilterButton("Received");
        Assert.assertEquals(receivedFilterButton.getText(), "Received");
        receivedFilterButton.click();
        Assert.assertTrue(historySection.isFilterSelected("Received"));
        Assert.assertFalse(historySection.getVisibleBadges().isEmpty());

        // Filter history by "Given"
        WebElement givenFilterButton = historySection.getFilterButton("Given");
        Assert.assertEquals(givenFilterButton.getText(), "Given");
        givenFilterButton.click();
        Assert.assertTrue(historySection.isFilterSelected("Given"));
        // NOTE: Since "Given" might not have badges, we don't assert for visible badges here
    }
}
