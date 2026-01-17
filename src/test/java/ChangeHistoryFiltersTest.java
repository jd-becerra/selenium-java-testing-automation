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

        WebElement allFilterButton = historySection.getFilterButton("All");
        Assert.assertEquals(allFilterButton.getText(), "All");
        allFilterButton.click();
        Assert.assertTrue(historySection.isFilterSelected("All"));

        WebElement receivedFilterButton = historySection.getFilterButton("Received");
        Assert.assertEquals(receivedFilterButton.getText(), "Received");
        receivedFilterButton.click();
        Assert.assertTrue(historySection.isFilterSelected("Received"));

        WebElement givenFilterButton = historySection.getFilterButton("Given");
        Assert.assertEquals(givenFilterButton.getText(), "Given");
        givenFilterButton.click();
        Assert.assertTrue(historySection.isFilterSelected("Given"));
    }
}
