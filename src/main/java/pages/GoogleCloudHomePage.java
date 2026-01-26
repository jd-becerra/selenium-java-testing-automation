package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.Log;

/**
 * Page object representing the Google Cloud main homepage.
 *
 * Provides access to the search functionality for navigating
 * to other pages, including the Pricing Calculator.
 */
public class GoogleCloudHomePage extends BasePage {
    private SearchContext root;

    // Locators
    @FindBy(xpath = "//div[@jsname='Ohx1pb']")
    private WebElement openSearchButton;

    @FindBy(xpath = "//input[@aria-label='Search' and @aria-expanded='true']")
    private WebElement searchInput;

    /**
     * Performs a search on the Google Cloud homepage.
     *
     * @param query Search query string
     * @return SearchResultsPage instance containing the results
     */
    public SearchResultsPage performSearch(String query) {
        Log.info("Opening search panel");
        wait.until(
            ExpectedConditions.elementToBeClickable(openSearchButton)
        ).click();


        Log.info("Waiting for search input");
        wait.until(ExpectedConditions.elementToBeClickable(searchInput));

        Log.info("Typing search text: " + query);
        searchInput.sendKeys(query);
        searchInput.sendKeys(Keys.ENTER);

        return new SearchResultsPage();
    }
}