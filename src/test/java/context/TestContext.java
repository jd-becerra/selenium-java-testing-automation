package context;

import driver.DriverManager;

public class TestContext {
    private final String baseUrl;

    public TestContext(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public void open() {
        DriverManager.getDriver().get(baseUrl);
    }
}
