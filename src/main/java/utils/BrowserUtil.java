package utils;

import driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;

import java.util.ArrayList;

/**
 * Utility class for managing browser tabs and windows.
 *
 * Provides convenience methods for opening, closing, and switching
 * between tabs in the current WebDriver session.
 */

public class BrowserUtil {

    /**
     * Opens a new browser tab and switches the driver context to it.
     */
    public static void openNewTab() {
        WebDriver driver = DriverManager.getDriver();
        driver.switchTo().newWindow(WindowType.TAB);
    }

    /**
     * Switches the driver context to the most recently opened tab.
     */
    public static void switchToLastTab() {
        WebDriver driver = DriverManager.getDriver();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabs.size() - 1));
    }

    /**
     * Closes the current tab and switches back to the previous one.
     * If only one tab is open, no action is taken.
     */
    public static void closeCurrentTabAndSwitchBack() {
        WebDriver driver = DriverManager.getDriver();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

        if (tabs.size() <= 1) return;

        driver.close();
        driver.switchTo().window(tabs.get(tabs.size() - 2));
    }

    /**
     * @return Handle of the current browser tab
     */
    public static String getCurrentTab() {
        return DriverManager.getDriver().getWindowHandle();
    }

    /**
     * Closes all tabs except the one specified by {@code exceptionTab}.
     *
     * @param exceptionTab Handle of the tab to keep open
     */
    public static void closeAllTabsExcept(String exceptionTab) {
        WebDriver driver = DriverManager.getDriver();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

        for (String tab : tabs) {
            if (!tab.equals(exceptionTab)) {
                driver.switchTo().window(tab);
                driver.close();
            }
        }

        driver.switchTo().window(exceptionTab);
    }

    /**
     * Switches the driver context to the tab with the given handle.
     *
     * @param tab Handle of the tab to switch to
     * @throws IllegalArgumentException if the tab is null or does not exist
     */
    public static void switchToTab(String tab) {
        WebDriver driver = DriverManager.getDriver();

        if (tab == null) {
            throw new IllegalArgumentException("Tab handle cannot be null");
        }

        if (!driver.getWindowHandles().contains(tab)) {
            throw new IllegalArgumentException(
                "No such tab/window handle exists: " + tab
            );
        }

        driver.switchTo().window(tab);
    }
}
