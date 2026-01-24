import components.ComputeEngineForm;
import model.ComputeEngine;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.PricingCalculatorPage;
import pages.SearchResultsPage;
import providers.ComputeEngineDataProvider;

public class PricingCalculatorTest extends BaseTest{
    @Test(
        testName = "Verify Pricing Calculator Email Estimate",
        dataProvider = "n1Standard8",
        dataProviderClass = ComputeEngineDataProvider.class
    )
    public void verifyPricingCalculatorEmailEstimate(ComputeEngine engineData) {
        HomePage homePage = new HomePage();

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
    }
}
