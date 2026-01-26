import config.ConfigReader;
import model.Email;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.EmailHomePage;
import pages.EmailInboxPage;

/**
 * Test class responsible for validating basic email inbox functionality.
 *
 * Preconditions:
 * - Temporary email service base URL is configured.
 * - User can generate a random email address.
 * - Inbox page is accessible and able to receive emails.
 */
public class EmailTest extends BaseTest{
    public EmailTest() {
        super(ConfigReader.get("base.email"));
    }

    /**
     * Test Description:
     * Verifies that a generated temporary email inbox is accessible
     * and capable of receiving an email sent to itself.
     *
     * Test Steps:
     * 1. Open the temporary email home page.
     * 2. Generate a random email address.
     * 3. Navigate to the inbox associated with the generated email.
     * 4. Validate that the generated email address has a valid format.
     * 5. Send an email to the generated address.
     * 6. Retrieve the most recent email from the inbox.
     * 7. Verify that the received email body matches the sent content.
     *
     * Expected Result:
     * - Inbox is accessible.
     * - Email is successfully received.
     * - Email body matches the sent message.
     */
    @Test(
        testName = "Verify Email Inbox is Accessible",
        groups = {"smoke"}
    )
    public void verifyEmailInboxIsAccessible() {
        EmailHomePage emailHomePage = new EmailHomePage();
        EmailInboxPage inboxPage = emailHomePage.generateRandomEmail().goToInbox();
        String emailAddress = inboxPage.getEmailAddress();
        assertValidEmail(emailAddress);
        String emailBody = "Body test";

        inboxPage.sendEmail(
            new Email(
                emailAddress,
            "Subject Test",
                emailBody
            )
        );

        Assert.assertEquals(
            inboxPage.getMostRecentEmail().getBody(),
            emailBody
        );
    }
}
