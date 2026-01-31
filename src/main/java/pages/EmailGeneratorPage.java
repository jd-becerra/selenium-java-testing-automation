package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.ClipboardUtil;
import services.UiActions;

/**
 * Page object representing the email generation page.
 *
 * This page is responsible for generating a random temporary
 * email address and providing navigation to the associated inbox.
 */
public class EmailGeneratorPage extends BasePage{
    private final String generatedEmail;

    /**
     * Initializes the email generator page and retrieves
     * a newly generated temporary email address.
     */
    public EmailGeneratorPage() {
        wait.until(
            ExpectedConditions.urlContains("/email-generator")
        );

        this.generatedEmail = getRandomEmailGenerated();
    }

    /**
     * Scrolls the page to approximately half of its total height.
     * Used to ensure interactive elements are visible before interaction.
     */
    private void scrollToHalfPage() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        // Scroll to 50% of total page height
        js.executeScript("window.scrollTo(0, document.body.scrollHeight / 2);");
    }


    /**
     * Retrieves a randomly generated email address from the page
     * by copying it to the system clipboard.
     *
     * @return Generated temporary email address
     */
    public String getRandomEmailGenerated() {
        wait.until(
            ExpectedConditions.urlContains("/email-generator")
        );
        scrollToHalfPage();

        By copyToClipboardButton =
            By.id("cprnd");
        ui.scrollTo(copyToClipboardButton);
        ui.actionsClick(copyToClipboardButton);

        wait.until(driver ->
            ClipboardUtil.getClipboardText() != null &&
                ClipboardUtil.getClipboardText().contains("mail.com")
        );

        return ClipboardUtil.getClipboardText();
    }

    /**
     * Navigates to the inbox page associated with the generated email.
     *
     * @return EmailInboxPage instance for the generated email address
     */
    public EmailInboxPage goToInbox() {
        By goToInboxButton =
            By.xpath("//button[.//span[normalize-space()='Check Inbox']]");

        ui.actionsClick(goToInboxButton);

        return new EmailInboxPage(generatedEmail);
    }
}
