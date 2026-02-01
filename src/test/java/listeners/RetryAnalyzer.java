package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import services.ConfigReader;
import utils.Log;

/**
 * Implements retry logic for failed TestNG tests.
 *
 * This class retries a test up to a configurable maximum number of times.
 * The retry count is read from configuration (e.g., {@code test.retries}).
 * Useful for flaky UI tests or transient failures.
 */
public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;
    private static final int MAX_RETRIES =
        Integer.parseInt(ConfigReader.get("test.retries"));

    /**
     * Determines whether a failed test should be retried.
     *
     * This method is called automatically by TestNG when a test fails.
     * It increments the retry counter and returns true if the test should
     * be retried, false if it has reached the maximum retry count.
     *
     * @param result The result of the test that just failed
     * @return true if the test should be retried, false otherwise
     */
    @Override
    public boolean retry(ITestResult result) {
        Log.info("Set number of retries to: " + MAX_RETRIES);
        if (retryCount < MAX_RETRIES) {
            retryCount++;

            Log.warn(
                "Retrying test '" + result.getName() +
                    "' (" + retryCount + "/" + MAX_RETRIES + ")"
            );

            return true;
        }

        return false;
    }
}
