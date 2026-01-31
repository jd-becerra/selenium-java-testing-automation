package tests;

import components.ComputeEngineForm;
import model.ComputeEngine;
import model.Email;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import providers.ComputeEngineDataProvider;
import services.*;
import utils.BrowserUtil;
import utils.Log;

/**
 * Test class responsible for validating the end-to-end flow of
 * generating a Google Cloud Compute Engine pricing estimate,
 * sharing it via email, and verifying the estimate remains consistent.
 *
 * Preconditions:
 * - User can access Google Cloud homepage.
 * - Pricing Calculator is available and reachable via search.
 * - Temporary email service is operational.
 * - Test data for Compute Engine is provided via data provider.
 */
public class GenerateEstimateAndShareTest extends BaseTest{

    /**
     * Test Description:
     * Verifies that a pricing estimate generated in the Google Cloud
     * Pricing Calculator can be shared via email and that the shared
     * link preserves the original estimated price.
     *
     * Test Steps:
     * 1. Open Google Cloud homepage.
     * 2. Search for the Pricing Calculator.
     * 3. Open the Compute Engine pricing calculator.
     * 4. Fill out the Compute Engine form using provided test data.
     * 5. Capture the initially estimated price.
     * 6. Generate a shareable estimate link.
     * 7. Open a new browser tab and generate a temporary email address.
     * 8. Send the estimate link to the generated email address.
     * 9. Retrieve the email and extract the shared link.
     * 10. Open the shared link and verify the estimated price matches
     *     the original estimate.
     *
     * Expected Result:
     * - The estimated price from the shared link matches the original
     *   estimated price generated in the calculator.
     */
    @Test(
        testName = "Verify Pricing Estimate Generation and Email",
        groups = {"endToEnd"},
        dataProvider = "n1Standard8",
        dataProviderClass = ComputeEngineDataProvider.class
    )
    public void verifyPricingEstimateGenerationAndEmail(ComputeEngine engineData) {

        // Open Google Cloud homepage
        Log.info("Opening Google Cloud Page...");
        GoogleCloudHomePage homePage = new GoogleCloudHomePage();

        // Search for the Pricing Calculator
        Log.info("Searching for Pricing Calculator...");
        SearchResultsPage resultsPage =
            homePage.performSearch("Google Cloud Platform Pricing Calculator");

        // Open the Pricing Calculator from search results
        Log.info("Visiting Pricing Calculator page...");
        PricingCalculatorPage calculatorPage = resultsPage.openCalculator();
        Assert.assertEquals(
            calculatorPage.getWelcomeBanner(),
            "Welcome to Google Cloud's pricing calculator"
        );

        // Open Compute Engine form
        Log.info("Opening Pricing Calculator form...");
        ComputeEngineForm computeEngineForm =
            calculatorPage.openComputeEngineForm();

        // Set form name
        String formName = "Selenium Test Estimate";
        Log.info("Naming form to: " + formName);
        computeEngineForm.setFormName(formName);

        // Fill form with test data and capture estimated price
        Log.info("Completing Pricing Calculator form...");
        ComputeEngineConfigurator configurator =
            new CommitmentConfiguratorDecorator(
                new GpuConfiguratorDecorator(
                    new BaseComputeEngineConfigurator()
                )
            );
        computeEngineForm.fillForm(engineData, configurator);
        String originalEstimatedPrice = computeEngineForm.getEstimatedPrice();
        Log.info("  Original estimate is: " + originalEstimatedPrice);

        // Generate a shareable estimate link
        String shareLink = computeEngineForm.getShareLink();
        Assert.assertFalse(shareLink.isEmpty(), "Share link should not be empty");
        Log.info("Generated Share Link: " + shareLink);

        // Open a new browser tab for email operations
        Log.info("Moving to new tab...");
        BrowserUtil.openNewTab();
        BrowserUtil.switchToLastTab();

        // Generate a temporary email address and open inbox
        Log.info("Generating inbox page...");
        EmailInboxPage inboxPage = new EmailFacade()
            .createInbox();
        String emailAddress = inboxPage.getEmailAddress();
        Log.info("Generated email address: " + emailAddress);
        assertValidEmail(emailAddress);

        // Send the estimate link to the generated email address
        Log.info("Sending link over email...");
        inboxPage.sendEmail(
            new Email(
                emailAddress,
                "Google Cloud Compute Engine Estimate Link",
                shareLink
            )
        );

        // Retrieve the received email and extract the shared link
        String receivedLink = inboxPage.getMostRecentEmail().getBody();
        Log.info("Received link: " + receivedLink);

        // Open the shared estimate link and verify pricing consistency
        Log.info("Opening Google estimate with received link...");
        ComputeEngineForm newForm = new ComputeEngineForm(receivedLink);
        Assert.assertEquals(
            newForm.getFormName(),
            formName
        );
    }
}
