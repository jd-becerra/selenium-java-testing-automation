package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.Log;
import utils.ScreenshotUtil;

/**
 * TestNG listener handling test execution events.
 *
 * This listener captures screenshots and logs
 * diagnostic information on test failure.
 */
public class TestListener implements ITestListener {
    /**
     * Invoked when a test method fails.
     *
     * @param result Test result containing failure details
     */
    @Override
    public void onTestFailure(ITestResult result) {
        String path = ScreenshotUtil.takeScreenshot(result.getName());
        Log.error("Test failed. Screenshot saved at: " + path);
    }
}
