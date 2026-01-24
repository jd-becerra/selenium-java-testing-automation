package providers;

import model.ComputeEngine;
import org.testng.annotations.DataProvider;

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
                    "NVIDIA V100",
                    "Frankfurt (europe-west3)",
                    "Resource Based CUD - 1 Year"
                )
            }
        };
    }
}
