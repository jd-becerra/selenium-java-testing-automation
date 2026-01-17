package components;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GiveBadgeSection {
    private final WebDriver driver;
    private final FluentWait<SearchContext> rootWait;

    // Locators
    private final By addPersonInput = By.cssSelector("input[placeholder='Add person']");
    private final By searchInput = By.cssSelector("div.uui-input-box > input.uui-input");
    private final By commentField = By.id("heroesGiveBadgeCommentField");
    private final By personSelector = By.className("data-picker-cell");
    private final By submitButton = By.className("uui-button-box");

    public GiveBadgeSection(WebDriver driver, SearchContext root) {
        this.driver = driver;

        this.rootWait = new FluentWait<>(root)
            .withTimeout(Duration.ofSeconds(10))
            .pollingEvery(Duration.ofMillis(250))
            .ignoring(NoSuchElementException.class);

        By shadowRoot = By.className("GiveBadge_badgeLibraryWindow__gV4xl");
        waitElementInShadowRoot(shadowRoot);
    }

    private WebElement waitElementInShadowRoot(By locator) {
        return rootWait.until(ctx -> {
            WebElement el = ctx.findElement(locator);
            return el.isDisplayed() ? el : null;
        });
    }

    /**
     * Find a badge using their alt value and click on it.
     * @param altText Alternative text found in HTML tag
     */
    public void selectBadgeByAltText(String altText) {
        WebElement badge = waitElementInShadowRoot(By.cssSelector("img[data-testid='cy-badge'][alt='" + altText + "']"));
        badge.click();
    }

    public void selectFirstBadgeFound() {
        WebElement badge = waitElementInShadowRoot(By.cssSelector("img[data-testid='cy-badge']"));
        badge.click();
    }

    public void addPerson(String personName) {
        WebElement input = waitElementInShadowRoot(addPersonInput);

        ((JavascriptExecutor) driver).
            executeScript("arguments[0].click();", input);

        WebElement search = waitElementInShadowRoot(searchInput);
        new Actions(driver)
            .moveToElement(search)
            .sendKeys(personName)
            .perform();

        WebElement checkbox = rootWait
            .ignoring(StaleElementReferenceException.class)
            .until(ctx -> {
                for (WebElement cell : ctx.findElements(personSelector)) {
                    if (cell.getText().contains(personName)) {
                        return cell.findElement(By.cssSelector("input[type='checkbox']"));
                    }
                }
                return null;
            });

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
    }

    public void enterComment(String text) {
        WebElement textArea = waitElementInShadowRoot(commentField);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", textArea);

        new Actions(driver)
            .moveToElement(textArea)
            .click()
            .sendKeys(text)
            .perform();
    }

    public void submitBadge() {
        WebElement button = waitElementInShadowRoot(submitButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }
}
