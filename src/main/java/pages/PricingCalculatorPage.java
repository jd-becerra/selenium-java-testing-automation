package pages;

import components.ComputeEngineForm;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PricingCalculatorPage extends BasePage{

    // Locators
    @FindBy(xpath = "//h1[text()=concat(\"Welcome to Google Cloud\", \"'\", \"s pricing calculator\")]")
    private WebElement welcomeBanner;

    @FindBy(xpath = "//button[contains(normalize-space(.), 'Add to estimate')]")
    private WebElement addEstimateButton;

    @FindBy(xpath = "//h2[normalize-space(.)='Compute Engine']/ancestor::div[@role='button'][1]")
    private WebElement openComputeEngineButton;


    public PricingCalculatorPage() {
        wait.until(
            ExpectedConditions.visibilityOf(welcomeBanner)
        );
    }

    public String getWelcomeBanner() {
        return welcomeBanner.getText();
    }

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
