package pages;

import components.ComputeEngineForm;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page object representing the Google Cloud Pricing Calculator page.
 *
 * Provides access to calculator forms, including the Compute Engine form,
 * and the ability to add estimates.
 */
public class PricingCalculatorPage extends BasePage{

    // Locators
    @FindBy(xpath = "//h1[text()=concat(\"Welcome to Google Cloud\", \"'\", \"s pricing calculator\")]")
    private WebElement welcomeBanner;

    @FindBy(xpath = "//button[contains(normalize-space(.), 'Add to estimate')]")
    private WebElement addEstimateButton;

    @FindBy(xpath = "//h2[normalize-space(.)='Compute Engine']/ancestor::div[@role='button'][1]")
    private WebElement openComputeEngineButton;

    /**
     * Waits for the page to fully load by checking visibility
     * of the welcome banner.
     */
    public PricingCalculatorPage() {
        wait.until(
            ExpectedConditions.visibilityOf(welcomeBanner)
        );
    }

    /**
     * Retrieves the welcome banner text.
     *
     * @return Welcome banner string
     */
    public String getWelcomeBanner() {
        return welcomeBanner.getText();
    }

    /**
     * Opens the Compute Engine form within the calculator.
     *
     * @return ComputeEngineForm instance
     */
    public ComputeEngineForm openComputeEngineForm() {
        wait.until(
            ExpectedConditions.elementToBeClickable(addEstimateButton)
        ).click();

        wait.until(
            ExpectedConditions.elementToBeClickable(openComputeEngineButton)
        ).click();

        return new ComputeEngineForm();
    }

}
