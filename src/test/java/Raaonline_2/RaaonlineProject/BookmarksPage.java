package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class BookmarksPage extends BaseAction {

	private By NavigateToBookmarks = AppiumBy.accessibilityId("Bookmarks");

	public BookmarksPage(AppiumDriver driver) {
		super(driver);

	}

	public void NavigateToBookmarksPage() {
		System.out.println("Navigating to Bookmarks Page");
		click(NavigateToBookmarks);
	}

	 public void navigateToTab(String tabName) {
	        switch (tabName.toLowerCase()) {
	            case "videos":
	                click(AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Videos\")"));
	                break;
	            case "ebooks":
	                click(AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Ebooks\")"));
	                break;
	            case "slides":
	                click(AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Slides\")"));
	                break;
	            default:
	                throw new IllegalArgumentException("Unknown tab: " + tabName);
	        }
	    }


	// Dynamically get all Bookmarks names from the page
	public WebElement getBookmarksElementByName(String BookmarksName) {
		try {
			String safeName = BookmarksName.trim().replace("\"", "\\\"");
			WebElement BookmarksElement = driver
					.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"
							+ ".scrollIntoView(new UiSelector().text(\"" + safeName + "\"))"));
			System.out.println("✅ Found Bookmarks from API: " + safeName);
			return BookmarksElement;
		} catch (Exception e) {
			System.err.println("❌ Bookmarks not found: " + BookmarksName);
			return null;
		}
	}

}
