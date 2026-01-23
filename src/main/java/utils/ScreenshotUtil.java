package utils;

import driver.DriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtil {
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
