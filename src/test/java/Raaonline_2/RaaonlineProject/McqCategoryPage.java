package Raaonline_2.RaaonlineProject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class McqCategoryPage extends BaseAction {

	private By NavigateToMcqs = AppiumBy.androidUIAutomator("new UiSelector().description(\"MCQs\")");
	private By ViewPlansPopUp = AppiumBy.androidUIAutomator("new UiSelector().text(\"Upgrade to Premium\")");
	private By StartTest = AppiumBy.androidUIAutomator("new UiSelector().text(\"Start Test\")");

	public McqCategoryPage(AppiumDriver driver) {
		super(driver);
	}

	public void NavigateToMcqspage() {
		click(NavigateToMcqs);
	}

	public WebElement getMcqByName(String McqcategoryName, String mcqName) {
	    
	    // Scroll into view first
	    driver.findElement(AppiumBy.androidUIAutomator(
	            "new UiScrollable(new UiSelector().scrollable(true))"
	            + ".scrollIntoView(new UiSelector().textContains(\"" + mcqName + "\"))"));

	    // Get all matching elements
	    List<WebElement> elements = driver.findElements(
	            AppiumBy.androidUIAutomator(
	                    "new UiSelector().textContains(\"" + mcqName + "\")"));

	    if (elements.isEmpty()) {
	        throw new RuntimeException("No element found for: " + mcqName);
	    }

	    // Compare category name (data.name) with mcq name (data.mcqs.name)
	    if (McqcategoryName.equalsIgnoreCase(mcqName)) {
//	        System.out.println("Category & MCQ name are SAME → using instance(1) for: " + mcqName);
	        return elements.get(1);
	    } else {
//	        System.out.println("Category & MCQ name are DIFFERENT → using instance(0) for: " + mcqName);
	        return elements.get(0);
	    }
	}

	public WebElement getMcqElementByName(String Mcqs) {
		try {
			WebElement McqElement = driver
					.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"
							+ ".scrollIntoView(new UiSelector().text(\"" + Mcqs + "\"))"));
			System.out.println("✅ Found Mcq: " + Mcqs);
			return McqElement;
		} catch (Exception e) {
			System.err.println("❌ Mcqs not found in UI: " + Mcqs);
			return null;
		}
	}

	public boolean isMcqPurchased() {
		try {
			WebElement upgradePopup = driver.findElement(ViewPlansPopUp);
			if (upgradePopup.isDisplayed()) {
				System.out.println("   ❌ MCQ NOT Purchased - Upgrade popup displayed");
//				driver.navigate().back();
				return false;
			}
		} catch (Exception e) {

		}

		try {
			WebElement startTestBtn = driver.findElement(StartTest);
			if (startTestBtn.isDisplayed()) {
				System.out.println("   ✅ MCQ Purchased - Start Test button displayed");
				return true;
			}
		} catch (Exception e) {

		}

		return false;
	}

	public void StartTest() {
		click(StartTest);
	}
}
