package driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import utils.Log;

/**
 * Factory class responsible for creating and configuring
 * WebDriver instances based on the specified browser type.
 *
 * Supported browsers:
 * - Chrome (default)
 * - Firefox
 * - Edge
 *
 * WebDriver binaries are automatically managed using WebDriverManager.
 */
public class DriverFactory {
    /**
     * Creates and returns a WebDriver instance for the given browser.
     * @param browser String representation of the browser name
     * @return Configured WebDriver instance
     */
    public static WebDriver createDriver(String browser) {
        Log.info("Starting browser: " + browser);

        return switch (browser.toLowerCase()) {
            case "firefox" -> {
                WebDriverManager.firefoxdriver().setup();
                yield new FirefoxDriver();
            }
            case "edge" -> {
                WebDriverManager.edgedriver().setup();
                yield new EdgeDriver();
            }
            default -> {
                WebDriverManager.chromedriver().setup();
                yield new ChromeDriver();
            }
        };
    }
}
