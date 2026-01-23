package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PricingCalculatorPage extends BasePage{

    // Locators
    @FindBy(xpath = "//h1[text()=concat(\"Welcome to Google Cloud\", \"'\", \"s pricing calculator\")]")
    private WebElement welcomeBanner;

    public PricingCalculatorPage() {
        wait.until(
            ExpectedConditions.visibilityOf(welcomeBanner)
        );
    }

    public String getWelcomeBanner() {
        return welcomeBanner.getText();
    }

}
