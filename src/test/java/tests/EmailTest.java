package tests;

import context.TestContext;
import services.ConfigReader;
import model.Email;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.EmailInboxPage;
import services.EmailFacade;
import utils.Log;

/**
 * Test class responsible for validating basic email inbox functionality.
 *
 * Preconditions:
 * - Temporary email service base URL is configured.
 * - User can generate a random email address.
 * - Inbox page is accessible and able to receive emails.
 */
public class EmailTest extends BaseTest{
    @Override
    protected String getBaseUrl() {
        return ConfigReader.get("base.email");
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
        Log.info("===== TEST STARTED: Verify Email Inbox is Accessible =====");
        Log.info("Opening temporary email service...");

        // Generate inbox
        Log.info("Generating inbox page...");
        EmailInboxPage inboxPage = new EmailFacade().createInbox();
        Log.info("Inbox page opened successfully");

        String emailAddress = inboxPage.getEmailAddress();
        Log.info("Generated email address: " + emailAddress);
        assertValidEmail(emailAddress);

        // Send email
        String emailBody = "Body test";
        Log.info("Sending test email to self");
        Log.info("Email subject: Subject Test");
        Log.info("Email body: " + emailBody);

        inboxPage.sendEmail(
            new Email(
                emailAddress,
                "Subject Test",
                emailBody
            )
        );
        Log.info("Email sent successfully");

        // Receive and verify email
        Log.info("Retrieving most recent email...");
        String receivedBody = inboxPage.getMostRecentEmail().getBody();
        Log.info("Received email body: " + receivedBody);

        Assert.assertEquals(
            receivedBody,
            emailBody,
            "Received email body should match the sent content"
        );

        Log.info("Email inbox functionality verified successfully");
        Log.info("===== TEST COMPLETED SUCCESSFULLY =====");
    }
}
