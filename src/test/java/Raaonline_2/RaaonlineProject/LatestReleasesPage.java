package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class LatestReleasesPage extends BaseAction {

    private By NavigateLatestReleases = AppiumBy.accessibilityId("View all");

    public LatestReleasesPage(AppiumDriver driver) {
        super(driver);
    }

    public void NavigateToLatestReleasespage() {
        System.out.println("Navigating to LatestReleases Page");
        click(NavigateLatestReleases);
    }

    public void navigateToTab(String tabName) {
        click(AppiumBy.androidUIAutomator(
                "new UiSelector().textContains(\"" + tabName + "\")"));
    }

    public boolean isTabPresent(String tabName) {
        try {
            By tabLocator = AppiumBy.androidUIAutomator(
                    "new UiSelector().textContains(\"" + tabName + "\")"
            );
            return driver.findElement(tabLocator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Dynamically get all LatestReleases names from the page
    public WebElement getLatestReleasesElementByName(String LatestReleasesName) {
        try {
            String safeName = LatestReleasesName.trim().replace("\"", "\\\"");

            WebElement element = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(new UiSelector().textContains(\"" + safeName + "\"))"
                    )
            );

            System.out.println("✅ Found LatestReleases: " + safeName);
            return element;

        } catch (Exception e) {
            System.err.println("❌ LatestReleases not found: " + LatestReleasesName + " — " + e.getMessage());
            return null;
        }
    }
}
