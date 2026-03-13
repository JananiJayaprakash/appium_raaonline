package Raaonline_2.RaaonlineProject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class SubCategoryPage extends BaseAction {

    private By navigateToVideos = AppiumBy.accessibilityId("Videos");
    
    public SubCategoryPage(AppiumDriver driver) {
        super(driver);
    }

    public void navigateToVideosPage() {
        System.out.println("🔹 Navigating to Videos Page");
        click(navigateToVideos);
    }

    // 🔹 Scroll and click subcategory by visible text
    public void scrollAndClickSubCategory(String subCategoryName) throws Exception {
        System.out.println("🔹 Scrolling to find subcategory: " + subCategoryName);

        try {
            // ✅ Use className since resourceId is null
            String uiScroll = "new UiScrollable(new UiSelector()"
                    + ".className(\"android.widget.HorizontalScrollView\")"
                    + ".instance(0))" // First scrollable = horizontal subcategory
                    + ".setAsHorizontalList()"
                    + ".setMaxSearchSwipes(10)"
                    + ".scrollIntoView(new UiSelector()"
                    + ".textContains(\"" + subCategoryName + "\"))";

            WebElement element = driver.findElement(AppiumBy.androidUIAutomator(uiScroll));
            element.click();
            System.out.println("✅ Clicked subcategory: " + subCategoryName);
           
            Thread.sleep(2000);
            
        } catch (Exception e) {
            System.out.println("❌ Unable to find subcategory: " + subCategoryName);
            e.printStackTrace();
            throw e;
        }
    }

    public boolean scrollToCourse(String courseName) {
    	try {
            // ✅ Use className "android.widget.ScrollView" (from your error log)
            String uiScroll = "new UiScrollable(new UiSelector()"
                    + ".className(\"android.widget.ScrollView\")"
                    + ".instance(0))" // The vertical scroll for courses
                    + ".setAsVerticalList()"
                    + ".setMaxSearchSwipes(30)"
                    + ".scrollIntoView(new UiSelector()"
                    + ".textContains(\"" + courseName + "\"))";

            driver.findElement(AppiumBy.androidUIAutomator(uiScroll));
            System.out.println("✅ Found course: " + courseName);
            return true;
            
        } catch (Exception e) {
            System.out.println("❌ Could not find course: " + courseName);
            System.out.println("❌ Exception: " + e.getMessage());
            
            // 🔍 Try alternative method
            return tryAlternativeScroll(courseName);
        }
    }
    
    private boolean tryAlternativeScroll(String courseName) {
        try {
            System.out.println("🔄 Trying alternative scroll...");
            
            // Try scrolling ANY scrollable element
            String uiScroll = "new UiScrollable(new UiSelector()"
                    + ".scrollable(true))"
                    + ".scrollForward()"
                    + ".scrollIntoView(new UiSelector()"
                    + ".textContains(\"" + courseName + "\"))";
            
            driver.findElement(AppiumBy.androidUIAutomator(uiScroll));
            System.out.println("✅ Found via alternative method!");
            return true;
            
        } catch (Exception ex) {
            System.out.println("❌ Alternative method failed too");
            
            // 🔍 Debug: Show what's visible
            printVisibleText();
            logAllScrollableViews();
            
            return false;
        }
    }
    
    public void printVisibleText() {
        try {
            System.out.println("\n📋 === VISIBLE TEXT ON SCREEN ===");
            List<WebElement> textElements = driver.findElements(
                AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.TextView\")")
            );
            
            int count = 0;
            for (WebElement el : textElements) {
                String text = el.getText();
                if (text != null && !text.trim().isEmpty() && text.length() > 2) {
                    System.out.println("  📝 " + text);
                    count++;
                    if (count >= 30) break; // Limit output
                }
            }
            System.out.println("=".repeat(40) + "\n");
            
        } catch (Exception e) {
            System.out.println("⚠ Could not retrieve visible text");
        }
    }


    public void waitForSubcategoryHeader(String expectedHeader) {
        System.out.println("⏳ Waiting for subcategory header: " + expectedHeader);
        By header = AppiumBy.androidUIAutomator("new UiSelector().textContains(\"" + expectedHeader + "\")");
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(header));
        System.out.println("✅ Subcategory loaded: " + expectedHeader);
    }

    public void waitForCourseToAppear(String courseName) {
        System.out.println("⏳ Waiting for course: " + courseName);
        By courseLocator = AppiumBy.androidUIAutomator(
                "new UiSelector().textContains(\"" + courseName + "\")");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(courseLocator));
        System.out.println("✅ Course visible: " + courseName);
    }
    
    public void logAllScrollableViews() {
        List<WebElement> scrollables = driver.findElements(
            AppiumBy.androidUIAutomator("new UiSelector().scrollable(true)")
        );

        System.out.println("🔍 Found " + scrollables.size() + " scrollable views:");

        for (int i = 0; i < scrollables.size(); i++) {
            WebElement el = scrollables.get(i);
            System.out.println("➡ [" + i + "] ResourceId: " + el.getAttribute("resourceId"));
            System.out.println("➡ [" + i + "] Class: " + el.getAttribute("className"));
        }
    }

}
