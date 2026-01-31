package pages;

import services.ConfigReader;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page object representing the home page of the temporary
 * email service.
 *
 * This page provides access to the email generator feature.
 */
public class EmailHomePage extends BasePage{
    // Locators
    @FindBy(xpath = "//a[@title='Disposable Email Address Generator creates a new fake email for you in one click! Freely use this anounymous email on Internet']")
    private WebElement randomEmailButton;

    /**
     * Opens the temporary email service home page.
     */
    public EmailHomePage() {
        driver.get(ConfigReader.get("base.email"));
    }

    /**
     * Generates a random temporary email address and navigates
     * to the email generator page.
     *
     * @return EmailGeneratorPage instance
     */
    public EmailGeneratorPage generateRandomEmail() {
        wait.until(
            ExpectedConditions.elementToBeClickable(randomEmailButton)
        ).click();

        return new EmailGeneratorPage();
    }
}
