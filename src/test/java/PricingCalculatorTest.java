import components.ComputeEngineForm;
import model.ComputeEngine;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import providers.ComputeEngineDataProvider;
import utils.BrowserUtil;

/**
 * Test class responsible for validating accessibility of the
 * Google Cloud Pricing Calculator.
 *
 * Preconditions:
 * - Google Cloud homepage is accessible.
 * - Pricing Calculator is discoverable via site search.
 */
public class PricingCalculatorTest extends BaseTest{

    /**
     * Test Description:
     * Verifies that the Google Cloud Pricing Calculator can be accessed
     * through the search functionality and loads successfully.
     *
     * Test Steps:
     * 1. Open Google Cloud homepage.
     * 2. Perform a search for the Pricing Calculator.
     * 3. Open the Pricing Calculator from the search results.
     * 4. Verify that the calculator welcome banner is displayed.
     *
     * Expected Result:
     * - Pricing Calculator page opens successfully.
     * - Welcome banner text matches the expected value.
     */
    @Test(
        testName = "Verify Pricing Calculator Is Accessible",
        groups = {"smoke"}
    )
    public void verifyPricingCalculatorIsAccessible() {
        GoogleCloudHomePage homePage = new GoogleCloudHomePage();

        SearchResultsPage resultsPage =
            homePage.performSearch("Google Cloud Platform Pricing Calculator");

        PricingCalculatorPage calculatorPage = resultsPage.openCalculator();
        Assert.assertEquals(
            calculatorPage.getWelcomeBanner(),
            "Welcome to Google Cloud's pricing calculator"
        );
    }
}
