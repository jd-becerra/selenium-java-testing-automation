package pages;

import config.ConfigReader;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class EmailHomePage extends BasePage{
    // Locators
    @FindBy(xpath = "//a[@title='Disposable Email Address Generator creates a new fake email for you in one click! Freely use this anounymous email on Internet']")
    private WebElement randomEmailButton;

    public EmailHomePage() {
        driver.get(ConfigReader.get("base.email"));
    }

    public EmailGeneratorPage generateRandomEmail() {
        wait.until(
            ExpectedConditions.elementToBeClickable(randomEmailButton)
        ).click();

        return new EmailGeneratorPage();
    }
}
