import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.PricingCalculatorPage;
import pages.SearchResultsPage;

public class PricingCalculatorTest extends BaseTest{
    @Test
    public void verifyPricingCalculatorEmailEstimate() {
        HomePage homePage = new HomePage();

        SearchResultsPage resultsPage =
            homePage.performSearch("Google Cloud Platform Pricing Calculator");

        PricingCalculatorPage calculatorPage = resultsPage.openCalculator();
        Assert.assertEquals(
            calculatorPage.getWelcomeBanner(),
            "Welcome to Google Cloud's pricing calculator"
        );
    }
}
