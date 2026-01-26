package utils;

import driver.DriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;

/**
 * Utility class for capturing screenshots of the current browser window.
 *
 * Screenshots are saved in the "screenshots" folder with a timestamp.
 */
public class ScreenshotUtil {
    /**
     * Captures a screenshot and saves it to the screenshots directory.
     *
     * @param testName Name of the test, used as part of the screenshot file name
     * @return Path to the saved screenshot file
     */
    public static String takeScreenshot(String testName) {
        File src = ((TakesScreenshot) DriverManager.getDriver())
            .getScreenshotAs(OutputType.FILE);

        String path = "screenshots/" + testName + "_" + System.currentTimeMillis() + ".png";
        File dest = new File(path);

        try {
            FileUtils.copyFile(src, dest);
        } catch (IOException e) {
            Log.error("Screenshot failed");
        }
        return path;
    }
}
