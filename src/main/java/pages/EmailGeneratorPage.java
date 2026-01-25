package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.BrowserUtil;
import utils.ClipboardUtil;

import java.time.Duration;

public class EmailGeneratorPage extends BasePage{
    private final String generatedEmail;

    public EmailGeneratorPage() {
        wait.until(
            ExpectedConditions.urlContains("/email-generator")
        );

        this.generatedEmail = getRandomEmailGenerated();
    }

    private void scrollToHalfPage() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        // Scroll to 50% of total page height
        js.executeScript("window.scrollTo(0, document.body.scrollHeight / 2);");
    }

    public String getRandomEmailGenerated() {
        wait.until(
            ExpectedConditions.urlContains("/email-generator")
        );
        scrollToHalfPage();

        By copyToClipboardButton =
            By.id("cprnd");
        scrollTo(copyToClipboardButton);
        actionsClick(copyToClipboardButton);

        wait.until(driver ->
            ClipboardUtil.getClipboardText() != null &&
                ClipboardUtil.getClipboardText().contains("mail.com")
        );

        return ClipboardUtil.getClipboardText();
    }

    public EmailInboxPage goToInbox() {
        By goToInboxButton =
            By.xpath("//button[.//span[normalize-space()='Check Inbox']]");

        actionsClick(goToInboxButton);

        return new EmailInboxPage(generatedEmail);
    }
}
