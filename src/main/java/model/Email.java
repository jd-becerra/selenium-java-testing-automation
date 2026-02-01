package model;


/**
 * Data model representing an email message.
 *
 * This class is used for both sending emails and
 * representing received email content.
 */
public class Email {
    private String to = "";
    private final String subject;
    private final String body;

    /**
     * Accepts the receiver parameter, useful for sending emails.
     *
     * @param to Receiver's email address
     * @param subject Subject of email
     * @param body The main text for the email
     */
    public Email(String to, String subject, String body) {
        this.to = to;
        this.subject = subject;
        this.body = body;
    }

    /**
     * Accepts the receiver parameter, useful for retrieving received emails.
     *
     * @param subject Subject of email
     * @param body The main text for the email
     */
    public Email(String subject, String body) {
        this.subject = subject;
        this.body = body;
    }

    // Getters
    public String getTo() { return to; }
    public String getSubject() { return subject; }
    public String getBody() { return body; }
}
