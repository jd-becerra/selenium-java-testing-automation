package components;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;

public class ProfileHistorySection {
    private final WebDriver driver;
    private final SearchContext root;

    public ProfileHistorySection(WebDriver driver, SearchContext root) {
        this.driver = driver;
        this.root = root;
    }

}
