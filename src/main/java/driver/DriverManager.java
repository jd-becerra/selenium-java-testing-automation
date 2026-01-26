package driver;

import org.openqa.selenium.WebDriver;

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
     * Retrieves the currently active WebDriver instance.
     *
     * @return The active WebDriver instance, or null if none is set
     */
    public static WebDriver getDriver() {
        return driver;
    }


    /**
     * Sets the active WebDriver instance.
     *
     * @param newDriver WebDriver instance to be managed
     */
    public static void setDriver(WebDriver newDriver) {
        driver = newDriver;
    }

    /**
     * Quits the active WebDriver instance and clears the reference.
     * If no WebDriver is currently set, the method exits without action.
     */
    public static void quitDriver() {
        if (getDriver() == null)
            return;

        getDriver().quit();
        setDriver(null);
    }

}
