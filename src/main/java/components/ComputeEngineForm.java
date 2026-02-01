package components;

import model.ComputeEngine;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;
import services.ComputeEngineConfigurator;
import utils.ClipboardUtil;
import utils.Log;

/**
 * This class represents the web component for
 * the Compute Engine Form, which allows to set parameters
 * for a {@link ComputeEngine} and get an estimated price
 * based on the selected options.
 *
 * It works with multiple dynamic components, which are
 * represented with {@link By} locators.
 */
public class ComputeEngineForm extends BasePage {
    // Locators
    @FindBy(xpath ="//h1[@aria-label='Selected product title' and text()='Compute Engine']" )
    private WebElement formTitle;

    @FindBy(css = "div.egBpsb > span.w6Zsc.D0aEmf")
    private WebElement estimatedPriceDiv;

    @FindBy(xpath = "//textarea[@maxlength='36']")
    private WebElement formNameTextArea;

    // NOTE: To deal with dynamic content in the selectors, this class uses By locators
    // directly, instead of the @FindBy utility
    private final By numberOfInstancesInput =
        By.xpath("//div[normalize-space()='Number of instances*']/ancestor::div[contains(@class,'QiFlid')]//input[@type='number']");
    private final By machineSeriesSelector =
        By.xpath("//div[@aria-haspopup='listbox' and .//span[normalize-space()='Series']]");
    private final By machineTypeSelector =
        By.xpath("//div[@aria-haspopup='listbox' and .//span[normalize-space()='Machine type']]");
    private final By addGPUsToggle =
        By.xpath("//button[@aria-label='Add GPUs']");
    private final By gpuModelSelector =
        By.xpath("//div[@aria-haspopup='listbox' and .//span[normalize-space()='GPU Model']]");
    private final By gpuCountSelector =
        By.xpath("//div[@aria-haspopup='listbox' and .//span[normalize-space()='Number of GPUs']]");
    private final By regionSelector =
        By.xpath("//div[@aria-haspopup='listbox' and .//span[normalize-space()='Region']]");
    private final By committedUseSelector =
        By.xpath("//div[@aria-haspopup='listbox' and .//span[normalize-space()='Committed use discount options']]");
    private final By shareButton =
        By.xpath("//button[@aria-label='Open Share Estimate dialog']");
    private By copyLinkButton =
        By.xpath("//button[.//span[normalize-space()='Copy link']]");


    /**
     * Constructor.
     *
     * Wait until the title and Share Button are visible.
     */
    public ComputeEngineForm() {
        wait.until(
            ExpectedConditions.visibilityOfAllElements(
                formTitle,
                formNameTextArea
            )
        );

        Log.info("Compute Engine Form initialized.");
    }

    /**
     * Constructor with custom url.
     *
     * Wait until the title and Share Button are visible.
     */
    public ComputeEngineForm(String url) {
        driver.get(url);

        wait.until(
            ExpectedConditions.visibilityOfAllElements(
                formTitle
            )
        );

        Log.info("Compute Engine Form initialized with url: " + url);
    }

    public void setFormName(String name) {
        wait.until(
            ExpectedConditions.visibilityOf(formNameTextArea)
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].value='';", formNameTextArea);
        formNameTextArea.sendKeys(name);
    }

    public String getFormName() {
        return wait.until(
            ExpectedConditions.visibilityOf(formNameTextArea)
        ).getText();
    }

    /**
     * Fill form with desired parameters.
     *
     * @param engine Desired parameters for ComputeEngine
     */
    public void fillForm(
        ComputeEngine engine,
        ComputeEngineConfigurator configurator
    ) {
        configurator.configure(this, engine);
    }

    /**
     * Open share section, copy and return a new link.
     *
     * @return String of generated link (different every time)
     */
    public String getShareLink() {
        ui.actionsClick(shareButton);

        return copyShareLink();
    }

    /**
     * Click on "Copy Link" button, which generates a new share link and
     * copies it on the clipboard.
     *
     * @return String of generated link (different every time)
     */
    public String copyShareLink() {
        ClipboardUtil.clearClipboard();

        ui.actionsClick(copyLinkButton);

        wait.until(driver ->
            ClipboardUtil.getClipboardText() != null &&
                !ClipboardUtil.getClipboardText().isEmpty()
        );

        return ClipboardUtil.getClipboardText();
    }

    public String getEstimatedPrice() {
        return wait.until(
            ExpectedConditions.visibilityOf(estimatedPriceDiv)
        ).getText();
    }

    /**
     * Set desired number of instances.
     *
     * @param instances Number of instances to generate
     */
    public void setNumberOfInstances(int instances) {
        Log.info("Setting number of instances to: " + instances);

        WebElement input = ui.find(numberOfInstancesInput);
        ui.scrollTo(numberOfInstancesInput);
        input.clear();
        input.sendKeys(String.valueOf(instances));
    }

    /**
     * Set desired machine series.
     *
     * @param series Machine series (N1, N4, ...)
     */
    public void selectMachineSeries(String series) {
        Log.info("Setting Machine Series to: " + series);
        selectDropdownOption(machineSeriesSelector, series);
    }

    /**
     * Set desired machine type (depends on selected series).
     *
     * @param type Machine type
     */
    public void selectMachineType(String type) {
        Log.info("Setting Machine Type to: " + type);
        selectDropdownOption(machineTypeSelector, type);
    }

    /**
     * Enable "Add GPUs" option, and select desired model and number of GPUs.
     *
     * @param model GPU model
     * @param count Number of GPUs to add
     */
    public void enableGpu(String model, int count) {
        Log.info("Enabling GPUs");

        ui.scrollTo(addGPUsToggle);
        ui.actionsClick(addGPUsToggle);
        wait.until(ExpectedConditions.attributeToBe(addGPUsToggle, "aria-checked", "true"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(gpuModelSelector));
        wait.until(ExpectedConditions.visibilityOfElementLocated(gpuCountSelector));

        selectDropdownOption(gpuModelSelector, model);
        selectDropdownOption(gpuCountSelector, String.valueOf(count));
    }

    /**
     * Select the region where the instances will be located.
     *
     * @param region region where instances will be located
     */
    public void selectRegion(String region) {
        Log.info("Selecting region: '" + region + "'");
        selectDropdownOption(regionSelector, region);
    }

    /**
     * Select commitment plan, which generates a discount accordingly
     *
     * @param commitment String of commitment plan
     */
    public void selectCommitment(String commitment) {
        Log.info("Selecting commitment plan: '" + commitment + "'");
        selectDropdownOption(committedUseSelector, commitment);
    }

    /**
     * Pick an option from a selector by clicking on it, looking for the option
     * and selecting it.
     *
     * @param selector Locator for the selector
     * @param value Displayed text for the desired option
     */
    public void selectDropdownOption(By selector, String value) {
        ui.scrollTo(selector);
        ui.actionsClick(selector);

        wait.until(ExpectedConditions.attributeToBe(selector, "aria-expanded", "true"));

        By option =  By.xpath(
            "//li[@role='option' and .//span[normalize-space()='" + value + "']]"
        );

        ui.scrollTo(option);
        ui.actionsClick(option);

        wait.until(ExpectedConditions.attributeToBe(selector, "aria-expanded", "false"));
    }
}
