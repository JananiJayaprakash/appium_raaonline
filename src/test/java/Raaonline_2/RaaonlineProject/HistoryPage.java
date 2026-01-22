package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class HistoryPage extends BaseAction {

	private By NavigateToHistory = AppiumBy.accessibilityId("History");

	public HistoryPage(AppiumDriver driver) {
		super(driver);
	}

	public void NavigateToHistoryPage() {
		click(NavigateToHistory);
	}

	public WebElement scrollToVideoByName(String videoName) {
		try {
			String safe = videoName.replace("\"", "\\\"");

//			String uiScroll = "new UiScrollable(new UiSelector().scrollable(true))"
//					+ ".scrollIntoView(new UiSelector().descriptionContains(\"" + safe + "\"))";

			String uiScroll = "new UiScrollable(new UiSelector().scrollable(true))" + ".setMaxSearchSwipes(50)"
					+ ".scrollIntoView(new UiSelector().textContains(\"" + safe + "\"))";

//			System.out.println("🔍 Scrolling for: " + safe);

			WebElement element = driver.findElement(AppiumBy.androidUIAutomator(uiScroll));

//	        if (element != null) {
//	            System.out.println("✅ Found video: " + element.getAttribute("content-desc"));
//	        }

			if (element != null) {
				System.out.println("✅ Found video: " + safe);
			}

			return element;

		} catch (

		Exception e) {
			System.out.println("❌ Scroll error: " + e.getMessage());
			return null;
		}
	}
}
