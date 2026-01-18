package components;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ShadowDOMUtils;

import java.util.List;
import java.util.NoSuchElementException;

/**
 * Component class that models the profile history section.
 *
 * This class provides functionality to interact with history filters
 * and to retrieve visible badge activity cards displayed in the profile.
 */
public class ProfileHistorySection {
    private final WebDriver driver;
    private final SearchContext root;
    private final ShadowDOMUtils shadowUtils = new ShadowDOMUtils();

    // Locators
    private final By buttonLocator = By.cssSelector("button.uui-button-box.uui-enabled.-clickable.-z6haZ.QSR4oU.uui-button");
    private final By badgeCardLocator = By.cssSelector(".FeedCards_news__14eC7");

    /**
     * Creates a new ProfileHistorySection component.
     *
     * @param driver WebDriver instance used for interactions
     * @param root   the shadow root or parent SearchContext of this section
     */
    public ProfileHistorySection(WebDriver driver, SearchContext root) {
        this.driver = driver;
        this.root = root;
    }

    /**
     * Retrieves a filter button by name.
     *
     * Supported filters are: All, Received, and Given.
     *
     * @param filterName name of the filter
     * @return the matching filter button, or null if not found
     * @throws UnsupportedOperationException if the filter name is not supported
     */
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

    /**
     * Checks whether a specific filter is currently selected.
     *
     * @param filterName name of the filter
     * @return true if the filter is selected, false otherwise
     * @throws NoSuchElementException if the filter button is not found
     */
    public boolean isFilterSelected(String filterName) {
        WebElement button = getFilterButton(filterName);

        if (button == null) {
            throw new NoSuchElementException("Filter button not found: " + filterName);
        }

        String classes = button.getAttribute("class");
        return classes != null && classes.contains("uui-fill-solid");
    }

    /**
     * Retrieves the list of visible badge history cards.
     *
     * @return a list of badge elements, possibly empty
     */
    public List<WebElement> getVisibleBadges() {
        return shadowUtils.waitForShadowElementsOrEmpty(
            root,
            badgeCardLocator
        );
    }
}
