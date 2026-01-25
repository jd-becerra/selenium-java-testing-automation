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

    public ComputeEngineForm() {
        wait.until(
            ExpectedConditions.visibilityOfAllElements(
                formTitle,
                shareButton
            )
        );

        Log.info("Compute Engine Form initialized.");
    }

    public void fillForm(ComputeEngine engine) {
        setNumberOfInstances(engine.getInstances());
        selectMachineSeries(engine.getMachineSeries());
        selectMachineType(engine.getMachineType());
        enableGpu(engine.getGpuModel(), engine.getGpuCount());
        selectRegion(engine.getLocation());
        selectCommitment(engine.getCommitment());
    }

    public String getShareLink() {
        shareButton.click();

        wait.until(
            ExpectedConditions.elementToBeClickable(copyLinkButton)
        ).click();

        wait.until(driver -> ClipboardUtil.getClipboardText() != null);

        return ClipboardUtil.getClipboardText();
    }

    private void setNumberOfInstances(int instances) {
        Log.info("Setting number of instances to: " + instances);

        WebElement input = find(numberOfInstancesInput);
        scrollTo(numberOfInstancesInput);
        input.clear();
        input.sendKeys(String.valueOf(instances));
    }

    private void selectMachineSeries(String series) {
        Log.info("Setting Machine Series to: " + series);
        selectDropdownOption(machineSeriesSelector, series);
    }

    private void selectMachineType(String type) {
        Log.info("Setting Machine Type to: " + type);
        selectDropdownOption(machineTypeSelector, type);
    }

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

    private void selectRegion(String region) {
        Log.info("Selecting region: '" + region + "'");
        selectDropdownOption(regionSelector, region);
    }

    private void selectCommitment(String commitment) {
        Log.info("Selecting commitment plan: '" + commitment + "'");
        selectDropdownOption(committedUseSelector, commitment);
    }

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
