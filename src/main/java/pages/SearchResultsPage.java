package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.Log;

/**
 * Page object representing the Google Cloud search results page.
 *
 * Provides access to search result links, including the Pricing Calculator.
 */
public class SearchResultsPage extends BasePage {
    //Locators
    @FindBy(xpath = "//a[@track-type='search-result']")
    private WebElement calculatorLink;

    /**
     * Waits until the search results page is fully loaded.
     */
    public SearchResultsPage() {
        wait.until(ExpectedConditions.urlContains("/search"));
        Log.info("Search results page loaded");
    }

    /**
     * Opens the first pricing calculator link found in the search results.
     *
     * @return PricingCalculatorPage instance
     */
    public PricingCalculatorPage openCalculator() {
        Log.info("Opening first pricing calculator link found.");

        wait.until(
            ExpectedConditions.elementToBeClickable(calculatorLink)
        ).click();

        return new PricingCalculatorPage();
    }
}
