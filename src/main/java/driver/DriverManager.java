package driver;

import org.openqa.selenium.WebDriver;
import utils.Log;

/**
 * Utility class responsible for managing the lifecycle of a
 * WebDriver instance within the application.
 *
 * This class provides centralized access to a single WebDriver
 * instance and ensures proper cleanup when the driver is no longer needed.
 */
public class DriverManager {
    private static WebDriver driver;

    /**
     * Private constructor to prevent instantiation
     */
    private DriverManager() {}

    /**
     * Retrieves the currently active WebDriver instance.
     *
     * @return The active WebDriver instance, or null if none is set
     */
    public static synchronized WebDriver getDriver() {
        return driver;
    }

    public static void setDriver(String browser) {
        if (driver != null)
            return;

        Log.info("Setting driver to: " + browser);
        driver = DriverFactory.createDriver(browser);
    }

    /**
     * Quits the active WebDriver instance and clears the reference.
     */
    public static void quitDriver() {
        Log.info("Clearing instance of WebDriver");
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

}
