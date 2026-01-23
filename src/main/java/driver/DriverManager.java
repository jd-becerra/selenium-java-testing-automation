package driver;

import org.openqa.selenium.WebDriver;

public class DriverManager {
    private static WebDriver driver;

    public static WebDriver getDriver() {
        return driver;
    }

    public static void setDriver(WebDriver newDriver) {
        driver = newDriver;
    }

    public static void quitDriver() {
        if (getDriver() == null)
            return;

        getDriver().quit();
        setDriver(null);
    }

}
