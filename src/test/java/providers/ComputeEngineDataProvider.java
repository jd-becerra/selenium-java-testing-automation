package providers;

import model.ComputeEngine;
import org.testng.annotations.DataProvider;


/**
 * Provides test data for ComputeEngine configurations to be used with TestNG.
 */
public class ComputeEngineDataProvider {
    @DataProvider(name = "n1Standard8")
    public static Object[][] n1Standard8() {
        return new Object[][]{
            {
                new ComputeEngine(
                    4,
                    1,
                    "N1",
                    "n1-standard-8",
                    // NOTE: NVIDIA Tesla V100 doesn't exist, and the other
                    // options don't offer the "europe-west3" region,
                    // so we choose NVIDIA T4 instead:
                    "NVIDIA T4",
                    "Frankfurt (europe-west3)",
                    "Resource-based CUD - 1 year"
                )
            }
        };
    }
}
