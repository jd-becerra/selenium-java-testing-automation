package components;

import model.ComputeEngine;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;
import utils.BrowserUtil;
import utils.ClipboardUtil;
import utils.Log;

public class ComputeEngineForm extends BasePage {
    // Locators
    @FindBy(xpath ="//h1[@aria-label='Selected product title' and text()='Compute Engine']" )
    private WebElement formTitle;

    @FindBy(xpath = "//button[@aria-label='Open Share Estimate dialog']")
    private WebElement shareButton;

    @FindBy(xpath = "//div[normalize-space()='Copy link']")
    private WebElement copyLinkButton;

    @FindBy(css = "div.egBpsb > span.w6Zsc.D0aEmf")
    private WebElement estimatedPriceDiv;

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

    /**
     * Constructor.
     *
     * Wait until the title and Share Button are visible.
     */
    public ComputeEngineForm() {
        wait.until(
            ExpectedConditions.visibilityOfAllElements(
                formTitle,
                shareButton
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
                formTitle,
                shareButton
            )
        );

        Log.info("Compute Engine Form initialized with url: " + url);
    }

    /**
     * Fill form with desired parameters.
     *
     * @param engine Desired parameters for ComputeEngine
     */
    public void fillForm(ComputeEngine engine) {
        setNumberOfInstances(engine.getInstances());
        selectMachineSeries(engine.getMachineSeries());
        selectMachineType(engine.getMachineType());
        enableGpu(engine.getGpuModel(), engine.getGpuCount());
        selectRegion(engine.getLocation());
        selectCommitment(engine.getCommitment());
    }

    /**
     * Open share section, copy and return a new link.
     *
     * @return String of generated link (different every time)
     */
    public String getShareLink() {
        shareButton.click();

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

        wait.until(
            ExpectedConditions.elementToBeClickable(copyLinkButton)
        ).click();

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
    private void setNumberOfInstances(int instances) {
        Log.info("Setting number of instances to: " + instances);

        WebElement input = find(numberOfInstancesInput);
        scrollTo(numberOfInstancesInput);
        input.clear();
        input.sendKeys(String.valueOf(instances));
    }

    /**
     * Set desired machine series.
     *
     * @param series Machine series (N1, N4, ...)
     */
    private void selectMachineSeries(String series) {
        Log.info("Setting Machine Series to: " + series);
        selectDropdownOption(machineSeriesSelector, series);
    }

    /**
     * Set desired machine type (depends on selected series).
     *
     * @param type Machine type
     */
    private void selectMachineType(String type) {
        Log.info("Setting Machine Type to: " + type);
        selectDropdownOption(machineTypeSelector, type);
    }

    /**
     * Enable "Add GPUs" option, and select desired model and number of GPUs.
     *
     * @param model GPU model
     * @param count Number of GPUs to add
     */
    private void enableGpu(String model, int count) {
        Log.info("Enabling GPUs");

        scrollTo(addGPUsToggle);
        actionsClick(addGPUsToggle);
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
    private void selectRegion(String region) {
        Log.info("Selecting region: '" + region + "'");
        selectDropdownOption(regionSelector, region);
    }

    /**
     * Select commitment plan, which generates a discount accordingly
     *
     * @param commitment String of commitment plan
     */
    private void selectCommitment(String commitment) {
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
    private void selectDropdownOption(By selector, String value) {
        scrollTo(selector);
        actionsClick(selector);

        wait.until(ExpectedConditions.attributeToBe(selector, "aria-expanded", "true"));

        By option =  By.xpath(
            "//li[@role='option' and .//span[normalize-space()='" + value + "']]"
        );

        scrollTo(option);
        actionsClick(option);

        wait.until(ExpectedConditions.attributeToBe(selector, "aria-expanded", "false"));
    }
}
