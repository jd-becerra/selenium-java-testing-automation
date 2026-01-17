package components;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ShadowDOMUtils;

import java.util.List;
import java.util.NoSuchElementException;

public class ProfileHistorySection {
    private final WebDriver driver;
    private final SearchContext root;
    private final ShadowDOMUtils shadowUtils = new ShadowDOMUtils();

    // Locators
    private final By buttonLocator = By.cssSelector("button.uui-button-box.uui-enabled.-clickable.-z6haZ.QSR4oU.uui-button");

    public ProfileHistorySection(WebDriver driver, SearchContext root) {
        this.driver = driver;
        this.root = root;
    }

    public WebElement getFilterButton(String filterName) {
        if (!filterName.equals("All") &&
            !filterName.equals("Received") &&
            !filterName.equals("Given")
        ) {
            throw new UnsupportedOperationException("Filter name not supported");
        }

        List<WebElement> buttons = shadowUtils.waitForShadowElements(
            root,
            buttonLocator
        );

        for (WebElement btn : buttons) {
            if (btn.getText().contains(filterName)) {
                return btn;
            }
        }

        return null;
    }

    public boolean isFilterSelected(String filterName) {
        WebElement button = getFilterButton(filterName);

        if (button == null) {
            throw new NoSuchElementException("Filter button not found: " + filterName);
        }

        String classes = button.getAttribute("class");
        return classes != null && classes.contains("uui-fill-solid");
    }

}
