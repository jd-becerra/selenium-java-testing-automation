package pages;

import model.Email;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import utils.Log;
import services.UiActions;

import java.time.Duration;

/**
 * Page object representing the inbox page for a generated
 * temporary email address.
 *
 * This page provides functionality for sending emails,
 * refreshing the inbox, and retrieving received messages.
 */
public class EmailInboxPage extends BasePage{
    private final String emailAddress;

    // Locators
    @FindBy(id = "newmail")
    private WebElement newEmailButton;

    @FindBy(id = "refresh")
    private WebElement refreshButton;

    /**
     * Initializes the inbox page for the specified email address.
     *
     * @param emailAddress Generated temporary email address
     */
    public EmailInboxPage(String emailAddress) {
        this.emailAddress = emailAddress;
        wait.until(
            ExpectedConditions.urlContains("/wm")
        );

        Log.info("Generated inbox for address: '" + emailAddress + "'");
    }

    /**
     * @return Email address associated with this inbox
     */
    public String getEmailAddress() {
        return emailAddress;
    }


    /**
     * Opens the email composition interface.
     */
    public void startNewEmail() {
        wait.until(ExpectedConditions.elementToBeClickable(newEmailButton)).click();
        switchToEmailIFrame();
    }

    /**
     * Sends an email using the provided email data.
     *
     * @param email Email object containing recipient, subject, and body
     */
    public void sendEmail(Email email) {
        startNewEmail();

        By toInput = By.id("msgto");
        wait.until(ExpectedConditions.visibilityOfElementLocated(toInput));
        ui.find(toInput).sendKeys(email.getTo());

        By subjectInput = By.id("msgsubject");
        wait.until(ExpectedConditions.visibilityOfElementLocated(subjectInput));
        ui.find(subjectInput).sendKeys(email.getSubject());

        By bodyTextArea = By.id("msgbody");
        wait.until(ExpectedConditions.visibilityOfElementLocated(bodyTextArea));
        ui.find(bodyTextArea).sendKeys(email.getBody());

        By sendEmailButton = By.id("msgsend");
        ui.find(sendEmailButton).click();

        driver.switchTo().defaultContent();
    }

    /**
     * Retrieves the most recently received email from the inbox.
     *
     * @return Email object representing the latest received email
     */
    public Email getMostRecentEmail() {
        By emailSubject =
            By.cssSelector("div.ellipsis.nw.b.f18");
        By emailBody = By.id("mail");

        new FluentWait<>(driver)
            .withTimeout(Duration.ofSeconds(10))
            .pollingEvery(Duration.ofSeconds(2))
            .ignoring(NoSuchElementException.class)
            .until(d -> {
                refresh();
                switchToEmailIFrame();
                return !d.findElements(emailSubject).isEmpty();
            });

        // The refresh button automatically selects the most recent email to display.
        switchToEmailIFrame();

        // There is no other locator for this element, so we use its classes

        String lastEmailSubject = wait.until(
            ExpectedConditions.visibilityOfElementLocated(emailSubject)
        ).getText().trim();
        String lastEmailBody = wait.until(
            ExpectedConditions.visibilityOfElementLocated(emailBody)
        ).getText().trim();

        return new Email(lastEmailSubject, lastEmailBody);
    }


    /**
     * Refreshes the inbox to check for new emails (makes sure we are focused on the
     * page's default content).
     */
    public void refresh() {
        driver.switchTo().defaultContent();
        wait.until(ExpectedConditions.elementToBeClickable(refreshButton)).click();
    }

    /**
     * Switches the driver context to the email content iframe.
     */
    private void switchToEmailIFrame() {
        driver.switchTo().defaultContent();

        By emailIFrame = By.id("ifmail");
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(emailIFrame));
    }
}
