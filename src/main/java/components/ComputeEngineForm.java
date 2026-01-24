package components;

import model.ComputeEngine;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;
import utils.Log;

public class ComputeEngineForm extends BasePage {
    // Locators
    @FindBy(xpath = "//h1[@aria-label='Selected product title' and text()='Compute Engine']")
    private WebElement formTitle;

    @FindBy(xpath = "//div[normalize-space()='Number of instances*']/ancestor::div[contains(@class,'QiFlid')]//input[@type='number']")
    private WebElement numberOfInstancesInput;

    @FindBy(xpath = "//div[@aria-haspopup='listbox' and .//span[@jsname='YRMmle' and normalize-space(.)='Series']]")
    private WebElement machineSeriesSelector;

    @FindBy(xpath = "//div[@aria-haspopup='listbox' and .//span[@jsname='YRMmle' and normalize-space(.)='Machine type']]")
    private WebElement machineTypeSelector;

    @FindBy(xpath = "//button[@aria-label='Add GPUs']")
    private WebElement addGPUsToggle;

    @FindBy(xpath = "//div[@aria-haspopup='listbox' and .//span[@jsname='YRMmle' and normalize-space(.)='GPU Model']]")
    private WebElement gpuModelSelector;

    @FindBy(xpath = "//div[@aria-haspopup='listbox' and .//span[@jsname='YRMmle' and normalize-space(.)='Number of GPUs']]")
    private WebElement gpuCountSelector;

    @FindBy(xpath = "//div[@aria-haspopup='listbox' and .//span[@jsname='YRMmle' and normalize-space(.)='Local SSD']]")
    private WebElement localSSDSelector;

    @FindBy(xpath = "//div[@aria-haspopup='listbox' and .//span[@jsname='YRMmle' and normalize-space(.)='Region']]")
    private WebElement regionSelector;

    @FindBy(xpath = "//div[@aria-haspopup='listbox' and .//span[@jsname='YRMmle' and normalize-space(.)='Committed use discount options']]")
    private WebElement committedUseSelector;

    public ComputeEngineForm() {
        wait.until(
            ExpectedConditions.visibilityOf(formTitle)
        );

        Log.info("Compute Engine Form initialized.");
    }

    public void fillForm(ComputeEngine engine) {
        setNumberOfInstances(engine.getInstances());
        selectMachineSeries(engine.getMachineSeries());
        selectMachineType(engine.getMachineType());

        // TODO: Finish methods
        enableGpu(engine.getGpuModel(), engine.getGpuCount());
        // selectRegion(engine.getLocation());
        // selectCommitment(engine.getCommitment());
    }

    private void scrollToElement(WebElement el) {
        wait.until(
            ExpectedConditions.visibilityOf(el)
        );

        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el
        );

        wait.until(ExpectedConditions.not(
            ExpectedConditions.attributeToBe(el, "aria-disabled", "true")
        ));

        wait.until(ExpectedConditions.elementToBeClickable(el));
    }

    private void setNumberOfInstances(int instances) {
        Log.info("Setting number of instances to: " + instances);

        numberOfInstancesInput.clear();
        numberOfInstancesInput.sendKeys(String.valueOf(instances));
    }

    private void selectMachineSeries(String machineSeries) {
        Log.info("Setting Machine Series to: '" + machineSeries + "'");

        scrollToElement(machineSeriesSelector);
        clickJavascriptElement(machineSeriesSelector);
        selectDropdownOption(machineSeriesSelector, machineSeries);
    }

    private void selectMachineType(String machineType) {
        Log.info("Setting Machine Type to: '" + machineType + "'");

        scrollToElement(machineTypeSelector);
        clickJavascriptElement(machineTypeSelector);
        selectDropdownOption(machineTypeSelector, machineType);
    }

    private void enableGpu(String gpuModel, int gpuCount) {
        scrollToElement(addGPUsToggle);
        clickJavascriptElement(addGPUsToggle);

        wait.until(
            ExpectedConditions.visibilityOfAllElements(
                gpuModelSelector,
                gpuCountSelector
            )
        );

        scrollToElement(gpuModelSelector);
        selectDropdownOption(gpuModelSelector, gpuModel);

        scrollToElement(gpuCountSelector);
        selectDropdownOption(gpuCountSelector, String.valueOf(gpuCount));
    }

    private void selectRegion(String region) {
        regionSelector.click();
        selectDropdownOption(regionSelector, region);
    }

    private void selectCommitment(String commitment) {
        committedUseSelector.click();
        selectDropdownOption(committedUseSelector, commitment);
    }

    private void selectDropdownOption(WebElement selector, String value) {
        Log.info("  Selecting option: " + value);

        wait.until(ExpectedConditions.attributeToBe(selector, "aria-expanded", "true"));

        By optionLocator = By.xpath(
            "//li[@role='option' and .//span[@jsname='K4r5Ff' and normalize-space()='" + value + "']]"
        );

        WebElement option = wait.until(
            ExpectedConditions.elementToBeClickable(optionLocator)
        );

        scrollToElement(option);

        clickJavascriptElement(option);
    }

    private void clickJavascriptElement(WebElement el) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
    }
}
