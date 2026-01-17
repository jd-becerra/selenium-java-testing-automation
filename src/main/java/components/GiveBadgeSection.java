package components;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.FluentWait;
import utils.ShadowDOMUtils;

import java.time.Duration;

public class GiveBadgeSection {
    private final WebDriver driver;
    private final SearchContext root;
    private final ShadowDOMUtils shadowUtils = new ShadowDOMUtils(); 
    
    // Locators
    private final By addPersonLocator = By.cssSelector("input[placeholder='Add person']");
    private final By searchInputLocator = By.cssSelector("div.uui-input-box > input.uui-input");
    private final By commentFieldLocator = By.id("heroesGiveBadgeCommentField");
    private final By personSelectorLocator = By.className("data-picker-cell");
    private final By submitButtonLocator = By.className("GiveBadge_sendButton__lz5aQ");

    public GiveBadgeSection(WebDriver driver, SearchContext root) {
        this.driver = driver;
        this.root = root;

        By shadowRootLocator = By.className("GiveBadge_badgeLibraryWindow__gV4xl");
        shadowUtils.waitForShadowElement(root, shadowRootLocator);
    }

    /**
     * Find a badge using their alt value and click on it.
     * @param altText Alternative text found in HTML tag
     */
    public void selectBadgeByAltText(String altText) {
        WebElement badge = shadowUtils.waitForShadowElement(
            root,
            By.cssSelector("img[data-testid='cy-badge'][alt='" + altText + "']")
        );
        badge.click();
    }

    public void selectFirstBadgeFound() {
        WebElement badge = shadowUtils.waitForShadowElement(
            root,
            By.cssSelector("img[data-testid='cy-badge']")
        );
        badge.click();
    }

    public void addPerson(String personName) {
        WebElement input = shadowUtils.waitForShadowElement(
            root,
            addPersonLocator
        );

        ((JavascriptExecutor) driver).
            executeScript("arguments[0].click();", input);

        WebElement search = shadowUtils.waitForShadowElement(
            root,
            searchInputLocator
        );
        new Actions(driver)
            .moveToElement(search)
            .sendKeys(personName)
            .perform();

        // Since there are many checkboxes, we need a custom case to wait
        // and check every time for one that contains the person's name.
        WebElement checkbox = new FluentWait<>(root)
            .withTimeout(Duration.ofSeconds(10))
            .pollingEvery(Duration.ofMillis(250))
            .ignoring(NoSuchElementException.class)
            .ignoring(StaleElementReferenceException.class)
            .until(ctx -> {
                for (WebElement cell : ctx.findElements(personSelectorLocator)) {
                    if (cell.getText().contains(personName)) {
                        return cell.findElement(By.cssSelector("input[type='checkbox']"));
                    }
                }
                return null;
            });

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
    }

    public void enterComment(String text) {
        WebElement textArea = shadowUtils.waitForShadowElement(
            root,
            commentFieldLocator
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", textArea);

        new Actions(driver)
            .moveToElement(textArea)
            .click()
            .sendKeys(text)
            .perform();
    }

    public void submitBadge() {
        WebElement button = shadowUtils.waitForShadowElement(
            root,
            submitButtonLocator
        );
        new Actions(driver)
            .moveToElement(button)
            .click()
            .perform();
    }
}
