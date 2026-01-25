package utils;

import driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;

import java.util.ArrayList;

public class BrowserUtil {
    public static void openNewTab() {
        WebDriver driver = DriverManager.getDriver();
        driver.switchTo().newWindow(WindowType.TAB);
    }

    public static void switchToLastTab() {
        WebDriver driver = DriverManager.getDriver();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabs.size() - 1));
    }

    public static void closeCurrentTabAndSwitchBack() {
        WebDriver driver = DriverManager.getDriver();

        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

        if (tabs.size() <= 1) return;

        // Close current tab and switch to previous tab
        driver.close();
        driver.switchTo().window(tabs.get(tabs.size() - 2));
    }

    public static String getCurrentTab() {
        return DriverManager
            .getDriver()
            .getWindowHandle();
    }

    public static void closeAllTabsExcept(String exceptionTab) {
        WebDriver driver = DriverManager.getDriver();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

        for (String tab : tabs) {
            if (!tab.equals(exceptionTab)) {
                driver.switchTo().window(tab); // switch to ad tab
                driver.close();                // close ad tab
            }
        }

        driver.switchTo().window(exceptionTab);
    }
}
