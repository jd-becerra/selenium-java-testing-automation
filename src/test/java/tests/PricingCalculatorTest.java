package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.Log;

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
        Log.info("===== TEST STARTED: Verify Pricing Calculator Is Accessible =====");

        // Open Google Cloud homepage
        Log.info("Opening Google Cloud homepage...");
        GoogleCloudHomePage homePage = new GoogleCloudHomePage();

        // Search for the Pricing Calculator
        Log.info("Searching for Pricing Calculator...");
        SearchResultsPage resultsPage =
            homePage.performSearch("Google Cloud Platform Pricing Calculator");
        Log.info("Search results page loaded");

        // Open the Pricing Calculator
        Log.info("Opening Pricing Calculator page...");
        PricingCalculatorPage calculatorPage = resultsPage.openCalculator();

        String welcomeBanner = calculatorPage.getWelcomeBanner();
        Log.info("Calculator welcome banner text: " + welcomeBanner);

        Assert.assertEquals(
            welcomeBanner,
            "Welcome to Google Cloud's pricing calculator",
            "Unexpected welcome banner text"
        );

        Log.info("Pricing Calculator accessibility verified successfully");
        Log.info("===== TEST COMPLETED SUCCESSFULLY =====");
    }
}
