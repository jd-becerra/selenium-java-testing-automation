import config.ConfigReader;
import org.testng.annotations.Test;
import pages.EmailHomePage;
import pages.EmailInboxPage;

public class EmailTest extends BaseTest{
    public EmailTest() {
        super(ConfigReader.get("base.email"));
    }

    @Test(
        testName = "Verify Email Inbox is Accessible",
        groups = {"smoke"}
    )
    public void verifyEmailInboxIsAccessible() {
        EmailHomePage emailHomePage = new EmailHomePage();
        EmailInboxPage inboxPage = emailHomePage.generateRandomEmail().goToInbox();
        String emailAddress = inboxPage.getEmailAddress();
        assertValidEmail(emailAddress);
        inboxPage.sendEmail(
            emailAddress,
            "Subject for the email",
            "Body for the email"
        );

    }
}
