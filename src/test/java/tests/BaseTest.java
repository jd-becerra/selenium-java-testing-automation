package tests;

import context.TestSession;
import services.ConfigReader;
import driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import utils.ClipboardUtil;
import context.TestContext;
import utils.Log;

/**
 * Base Taste class to initialize and close WebDriver for all tests
 */
// NOTE: Uncomment this line to implement screenshot listener
// @Listeners(TestListener.class)
public class BaseTest {
    protected TestContext context;

    /**
     * Overridable method to get the url to use in the test
     *
     * @return String of current url to use(can be overridden)
     */
    protected String getBaseUrl() {
        return ConfigReader.get("base.url");
    }

    /**
     * Create a {@link WebDriver}, clear clipboard and open page url.
     * It creates a single instance of WebDriver with DriverFactory
     * and calls it with DriverManager.
     *
     * We also log the information of the current session by
     * using a {@link TestSession} Singleton, and set
     * the context for the test (if overridden, it will
     * use a different url from its default setting).
     *
     * @param browser String representation of browser to create WebDriver
     */
    @Parameters("browser")
    @BeforeMethod(alwaysRun = true)
    public void setup(String browser) {
        TestSession session = TestSession.getInstance();

        Log.info("Starting test in env: " + session.getEnvironment());
        Log.info("Session started at: " + session.getStartTime());

        DriverManager.setDriver(browser);
        DriverManager.getDriver().manage().window().maximize();

        ClipboardUtil.clearClipboard();

        context = new TestContext(getBaseUrl());
        context.open();
    }

    /**
     * Close page WebDriver
     */
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }

    /**
     * Determine if email ends on "mail.com" to check if it's valid.
     *
     * @param email String representation for email
     */
    protected void assertValidEmail(String email) {
        Assert.assertFalse(
            email.isEmpty(),
            "Email address should not be empty"
        );
        Assert.assertTrue(
            email.contains("mail.com"),
            "Email address should end on 'mail.com'"
        );
    }
}
