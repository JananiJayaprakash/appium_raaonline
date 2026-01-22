package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class CoursePage extends BaseAction {
	private By NavigateToVideos = AppiumBy.accessibilityId("Videos");

	public CoursePage(AppiumDriver driver) {
		super(driver);
	}

	public void NavigateToVideosPage() {
		System.out.println("Navigating to Videos Page");
		click(NavigateToVideos);
	}

	// Scroll to subcategory and click
	public void scrollAndClickSubCategoryByText(String subCatName) {
		try {
			String uiSelector = "new UiScrollable(new UiSelector().scrollable(true))" + ".setMaxSearchSwipes(15)"
					+ ".scrollIntoView(new UiSelector().descriptionContains(\"" + subCatName + "\"))";
			WebElement subCat = driver.findElement(AppiumBy.androidUIAutomator(uiSelector));
			subCat.click();
			System.out.println("✅ Clicked SubCategory: " + subCatName);
		} catch (Exception e) {
			System.err.println("❌ Could not find subcategory: " + subCatName);
		}
	}

	// Scroll to course and click
	public void scrollAndClickCourseByText(String courseName) {
		try {
			String uiSelector = "new UiScrollable(new UiSelector().scrollable(true))" + ".setMaxSearchSwipes(10)"
					+ ".scrollIntoView(new UiSelector().descriptionContains(\"" + courseName + "\"))";
			WebElement course = driver.findElement(AppiumBy.androidUIAutomator(uiSelector));
			course.click();
			System.out.println("✅ Clicked Course: " + courseName);
		} catch (Exception e) {
			System.err.println("❌ Could not find course: " + courseName);
		}
	}
}