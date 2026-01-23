package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.Log;

public class SearchResultsPage extends BasePage {
    //Locators
    @FindBy(xpath = "//a[@track-type='search-result']")
    private WebElement calculatorLink;

    public SearchResultsPage() {
        wait.until(ExpectedConditions.urlContains("/search"));
        Log.info("Search results page loaded");
    }

    public PricingCalculatorPage openCalculator() {
        Log.info("Opening first pricing calculator link found.");

        wait.until(
            ExpectedConditions.elementToBeClickable(calculatorLink)
        ).click();

        return new PricingCalculatorPage();
    }
}
