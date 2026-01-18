package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;
import java.util.List;

/**
 * Utility class for interacting with elements inside Shadow DOM trees.
 */
public class ShadowDOMUtils {
    /**
     * Uses FluentWait to wait for an element in Shadow DOM to appear.
     *
     * @param root    the shadow root or parent {@link SearchContext}
     * @param locator the locator for the desired element
     * @return found {@link WebElement}
     * @throws org.openqa.selenium.TimeoutException if element not found in given time
     */
    public WebElement waitForShadowElement(SearchContext root, By locator) {
        return (WebElement) new FluentWait<>(root)
            .withTimeout(Duration.ofSeconds(10))
            .pollingEvery(Duration.ofMillis(250))
            .ignoring(NoSuchElementException.class)
            .until(ctx -> {
                WebElement el = ctx.findElement(locator);
                return el.isDisplayed() ? el : null;
            });
    }

    /**
     * Uses FluentWait to wait for a list of elements in Shadow DOM to appear.
     *
     * @param root    the shadow root or parent {@link SearchContext}
     * @param locator the locator for the desired elements
     * @return a list of {@link WebElement}
     * @throws org.openqa.selenium.TimeoutException if element not found in given time
     */
    public List<WebElement> waitForShadowElements(SearchContext root, By locator) {
        return new FluentWait<>(root)
            .withTimeout(Duration.ofSeconds(10))
            .pollingEvery(Duration.ofMillis(250))
            .ignoring(NoSuchElementException.class)
            .until(ctx -> {
                List<WebElement> elements = ctx.findElements(locator);

                boolean hasVisible = elements.stream()
                    .anyMatch(WebElement::isDisplayed);

                return hasVisible ? elements : null;
            });
    }

    /**
     * Retrieves a list of shadow DOM elements without applying any wait.
     *  This means we may get an empty list of elements (useful to check the lack of
     *  presence of an element).
     *
     * @param root    the shadow root or parent {@link SearchContext}
     * @param locator the locator for the desired elements
     * @return a list of {@link WebElement}s, possibly empty
     */
    public List<WebElement> waitForShadowElementsOrEmpty(SearchContext root, By locator) {
        return root.findElements(locator);
    }
}
