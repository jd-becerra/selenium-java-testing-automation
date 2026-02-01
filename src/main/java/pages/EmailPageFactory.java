package pages;

/**
 * Factory class for creating instances of email-related page objects.
 *
 * This class centralizes the creation of page objects used to
 * interact with the temporary email application.
 */
public class EmailPageFactory {

    /**
     * Creates a new instance of the email home page.
     *
     * @return EmailHomePage instance
     */
    public static EmailHomePage home() {
        return new EmailHomePage();
    }


    /**
     * Creates a new instance of the email generator page.
     *
     * @return EmailGeneratorPage instance
     */
    public static EmailGeneratorPage generator() {
        return new EmailGeneratorPage();
    }

    /**
     * Creates a new instance of the email inbox page for the given address.
     *
     * @param email Generated email address
     * @return EmailInboxPage instance associated with the email
     */
    public static EmailInboxPage inbox(String email) {
        return new EmailInboxPage(email);
    }
}
