package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.Log;
import utils.ScreenshotUtil;

public class TestListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        String path = ScreenshotUtil.takeScreenshot(result.getName());
        Log.error("Test failed. Screenshot saved at: " + path);
    }
}
