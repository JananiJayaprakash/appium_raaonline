package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class SubCategoryPage extends BaseAction {
	private By NavigateToVideos = AppiumBy.accessibilityId("Videos");
	//private By SltCourse = AppiumBy.androidUIAutomator("new UiSelector().text(\"Anesthesia machine\")");
	public SubCategoryPage(AppiumDriver driver) {
		super(driver);
	}

	public void NavigateToVideosPage() {
		System.out.println("Navigating to Videos Page");
		click(NavigateToVideos);
	}
//	public void SelectcourseInList() {
//		click(SltCourse);
//	}

	public void scrollAndClick(String visibleText) {
		System.out.println("Scrolling to find: " + visibleText);

		String uiSelector = "driver.findElement(AppiumBy.androidUIAutomator(\"new UiSelector().text(\\\"\" + visibleText + \"\\\")\")).click();\r\n";

		try {
			// Use WebElement instead of MobileElement
			WebElement element = driver.findElement(AppiumBy.androidUIAutomator(uiSelector));
			element.click();
			System.out.println("Clicked on subcategory: " + visibleText);
		} catch (Exception e) {
			System.err.println("Unable to find or click subcategory: " + visibleText);
			e.printStackTrace();
		}

	}
}
