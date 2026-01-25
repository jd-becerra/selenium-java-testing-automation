    package pages;

    import org.openqa.selenium.By;
    import org.openqa.selenium.WebDriver;
    import org.openqa.selenium.WebElement;
    import org.openqa.selenium.support.FindBy;
    import org.openqa.selenium.support.ui.ExpectedConditions;
    import utils.Log;

    public class EmailInboxPage extends BasePage{
        private final String emailAddress;

        // Locators
        @FindBy(id = "newmail")
        private WebElement newEmailButton;

        @FindBy(id = "ifmail")
        private WebElement emailIFrame;

        public EmailInboxPage(String emailAddress) {
            this.emailAddress = emailAddress;
            wait.until(
                ExpectedConditions.urlContains("/wm")
            );

            Log.info("Generated inbox for address: '" + emailAddress + "'");
        }

        public String getEmailAddress() {
            return emailAddress;
        }

        public void sendEmail(String to, String subject, String body) {
            wait.until(ExpectedConditions.elementToBeClickable(newEmailButton)).click();

            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(emailIFrame));

            By toInput = By.id("msgto");
            wait.until(ExpectedConditions.visibilityOfElementLocated(toInput));
            find(toInput).sendKeys(to);

            By subjectInput = By.id("msgsubject");
            wait.until(ExpectedConditions.visibilityOfElementLocated(subjectInput));
            find(subjectInput).sendKeys(subject);

            By bodyTextArea = By.id("msgbody");
            wait.until(ExpectedConditions.visibilityOfElementLocated(bodyTextArea));
            find(bodyTextArea).sendKeys(body);

            By sendEmailButton = By.id("msgsend");
            find(sendEmailButton).click();
        }
    }
