package pages;

public class EmailPageFactory {
    public static EmailHomePage home() {
        return new EmailHomePage();
    }

    public static EmailGeneratorPage generator() {
        return new EmailGeneratorPage();
    }

    public static EmailInboxPage inbox(String email) {
        return new EmailInboxPage(email);
    }
}
