package services;

import model.Email;
import pages.EmailGeneratorPage;
import pages.EmailHomePage;
import pages.EmailInboxPage;
import pages.EmailPageFactory;

/**
 * Facade providing a simplified interface for temporary email workflows
 * (hides complexity from the client).
 *
 * This class coordinates page objects to create inboxes,
 * generate email addresses, send emails, and retrieve messages
 * without exposing underlying navigation details.
 */
public class EmailFacade {

    /**
     * Creates a new temporary inbox and returns its page object.
     */
    public EmailInboxPage createInbox() {
        EmailHomePage home = new EmailHomePage();
        EmailGeneratorPage generator = home.generateRandomEmail();
        return generator.goToInbox();
    }

    /**
     * Returns the generated email address.
     */
    public String generateEmailAddress() {
         return EmailPageFactory
             .home()
             .generateRandomEmail()
             .getRandomEmailGenerated();
    }

    /**
     * Retrieves the most recent email from a newly created inbox.
     */
    public Email receiveLatestEmail() {
        return createInbox().getMostRecentEmail();
    }

    /**
     * Sends an email and returns the inbox used.
     */
    public EmailInboxPage sendEmail(Email email) {
        EmailInboxPage inbox = createInbox();
        inbox.sendEmail(email);
        return inbox;
    }

}
