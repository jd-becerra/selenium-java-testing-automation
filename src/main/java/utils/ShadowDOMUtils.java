package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;
import java.util.List;

public class ShadowDOMUtils {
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

    public List<WebElement> waitForShadowElementsOrEmpty(SearchContext root, By locator) {
        return root.findElements(locator);
    }
}
