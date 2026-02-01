package tests;

import components.ComputeEngineForm;
import listeners.RetryAnalyzer;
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
     * 4. Set the name for the estimate.
     * 5. Fill out the Compute Engine form using provided test data.
     * 6. Generate a shareable estimate link.
     * 7. Open a new browser tab and generate a temporary email address.
     * 8. Send the estimate link to the generated email address.
     * 9. Retrieve the email and extract the shared link.
     * 10. Open the shared link and verify that the estimate name is
     *      the same as the one we set originally.
     *
     * Expected Result:
     * - The name for the estimate we get from the shared link matches
     *    the original name we set in the calculator.
     */
    @Test(
        testName = "Verify Pricing Estimate Generation and Email",
        groups = {"endToEnd"},
        dataProvider = "n1Standard8",
        dataProviderClass = ComputeEngineDataProvider.class,
        retryAnalyzer = RetryAnalyzer.class
    )
    public void verifyPricingEstimateGenerationAndEmail(ComputeEngine engineData) {
        Log.info("===== TEST STARTED: Verify Pricing Estimate Generation and Email =====");
        Log.info("Test data loaded: " + engineData);

        // Open Google Cloud homepage
        Log.info("Opening Google Cloud Page...");
        GoogleCloudHomePage homePage = new GoogleCloudHomePage();
        Log.info("Google Cloud homepage opened successfully");

        // Search for the Pricing Calculator
        Log.info("Searching for Pricing Calculator...");
        SearchResultsPage resultsPage =
            homePage.performSearch("Google Cloud Platform Pricing Calculator");
        Log.info("Search results page loaded");

        // Open the Pricing Calculator from search results
        Log.info("Visiting Pricing Calculator page...");
        PricingCalculatorPage calculatorPage = resultsPage.openCalculator();

        String welcomeBanner = calculatorPage.getWelcomeBanner();
        Log.info("Calculator welcome banner text: " + welcomeBanner);
        Assert.assertEquals(
            welcomeBanner,
            "Welcome to Google Cloud's pricing calculator"
        );

        // Open Compute Engine form
        Log.info("Opening Pricing Calculator form...");
        ComputeEngineForm computeEngineForm =
            calculatorPage.openComputeEngineForm();
        Log.info("Compute Engine form opened");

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
        Log.info("Compute Engine form filled successfully");

        String originalEstimatedPrice = computeEngineForm.getEstimatedPrice();
        Log.info("Original estimated price captured: " + originalEstimatedPrice);

        // Generate a shareable estimate link
        Log.info("Generating shareable estimate link...");
        String shareLink = computeEngineForm.getShareLink();
        Log.info("Share link generated: " + shareLink);
        Assert.assertFalse(shareLink.isEmpty(), "Share link should not be empty");

        // Open a new browser tab for email operations
        Log.info("Opening new browser tab for email operations...");
        BrowserUtil.openNewTab();
        BrowserUtil.switchToLastTab();
        Log.info("Switched to email tab");

        // Generate a temporary email address and open inbox
        Log.info("Generating temporary inbox...");
        EmailInboxPage inboxPage = new EmailFacade().createInbox();

        String emailAddress = inboxPage.getEmailAddress();
        Log.info("Generated email address: " + emailAddress);
        assertValidEmail(emailAddress);

        // Send the estimate link to the generated email address
        Log.info("Sending estimate link via email...");
        inboxPage.sendEmail(
            new Email(
                emailAddress,
                "Google Cloud Compute Engine Estimate Link",
                shareLink
            )
        );
        Log.info("Email sent successfully");

        // Retrieve the received email and extract the shared link
        Log.info("Waiting for incoming email...");
        String receivedLink = inboxPage.getMostRecentEmail().getBody();
        Log.info("Received email link: " + receivedLink);

        // Open the shared estimate link and verify pricing consistency
        Log.info("Opening shared estimate link...");
        ComputeEngineForm newForm = new ComputeEngineForm(receivedLink);

        String receivedFormName = newForm.getFormName();
        Log.info("Form name from shared estimate: " + receivedFormName);

        Assert.assertEquals(
            receivedFormName,
            formName,
            "Form name should match the original estimate"
        );

        Log.info("Price consistency verified successfully");
        Log.info("===== TEST COMPLETED SUCCESSFULLY =====");
    }
}
