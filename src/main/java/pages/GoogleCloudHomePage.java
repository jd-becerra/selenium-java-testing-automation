package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.Log;

/**
 * Model for the main page of Google Cloud {@link  <a href="https://cloud.google.com/">...</a>}
 */
public class GoogleCloudHomePage extends BasePage {
    private SearchContext root;

    // Locators
    @FindBy(xpath = "//div[@jsname='Ohx1pb']")
    private WebElement openSearchButton;

    @FindBy(xpath = "//input[@aria-label='Search' and @aria-expanded='true']")
    private WebElement searchInput;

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