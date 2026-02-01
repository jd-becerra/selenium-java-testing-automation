package context;

import driver.DriverManager;

/**
 * Test context holding configuration required to start a test.
 *
 * This class is responsible for opening the application
 * using the configured base URL.
 */
public class TestContext {
    private final String baseUrl;

    /**
     * Creates a new test context.
     *
     * @param baseUrl Base application URL
     */
    public TestContext(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    /**
     * Opens the application in the current browser session.
     */
    public void open() {
        DriverManager.getDriver().get(baseUrl);
    }
}
