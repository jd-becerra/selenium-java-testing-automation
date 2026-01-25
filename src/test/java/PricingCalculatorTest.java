import components.ComputeEngineForm;
import model.ComputeEngine;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import providers.ComputeEngineDataProvider;
import utils.BrowserUtil;

public class PricingCalculatorTest extends BaseTest{
    @Test(
        testName = "Verify Pricing Calculator Email Estimate",
        groups = {"regression"},
        dataProvider = "n1Standard8",
        dataProviderClass = ComputeEngineDataProvider.class
    )
    public void verifyPricingCalculatorEmailEstimate(ComputeEngine engineData) {
        GoogleCloudHomePage homePage = new GoogleCloudHomePage();

        SearchResultsPage resultsPage =
            homePage.performSearch("Google Cloud Platform Pricing Calculator");

        PricingCalculatorPage calculatorPage = resultsPage.openCalculator();
        Assert.assertEquals(
            calculatorPage.getWelcomeBanner(),
            "Welcome to Google Cloud's pricing calculator"
        );

        ComputeEngineForm computeEngineForm =
            calculatorPage.openComputeEngineForm();

        computeEngineForm.fillForm(engineData);

        String shareLink = computeEngineForm.getShareLink();
        Assert.assertFalse(shareLink.isEmpty(), "Share link should not be empty");

        BrowserUtil.openNewTab();
        BrowserUtil.switchToLastTab();

        EmailHomePage emailHomePage = new EmailHomePage();
        EmailInboxPage inboxPage = emailHomePage.generateRandomEmail().goToInbox();
        String emailAddress = inboxPage.getEmailAddress();
        assertValidEmail(emailAddress);

        inboxPage.sendEmail(
            emailAddress,
            "Google Cloud Compute Engine Estimate",
            "Link: " + shareLink
        );
    }
}
