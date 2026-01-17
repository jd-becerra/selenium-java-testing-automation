package pages;

import org.openqa.selenium.WebDriver;

public class ProfilePage extends AbstractPage{
    private static final String URL = "https://next.telescope.epam.com/heroes/profile";

    // Locator


    public ProfilePage(WebDriver driver) {
        super(driver, URL);
    }

    @Override
    protected void waitForPageToLoad() {

    }
}
