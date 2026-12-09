package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class SearchPage extends BaseAction{
	
	private By SearchIcon = AppiumBy.androidUIAutomator("new UiSelector().className(\"com.horcrux.svg.SvgView\").instance(1)");

	public SearchPage(AppiumDriver driver) {
		super(driver);
	}
	
	public void SearchIcon() {
		System.out.println("Navigating to Search Page");
		click(SearchIcon);
	}

	public void enterSearchQuery(String query) {
	    WebElement searchBox = driver.findElement(By.xpath("//android.widget.EditText[@hint='Search for Videos']"));
	    searchBox.clear();
	    searchBox.sendKeys(query);  // ✅ types into search bar
	}
	
	public WebElement scrollToVideoByName(String videoName) {
		try {
			String safe = videoName.replace("\"", "\\\"");

			String uiScroll = "new UiScrollable(new UiSelector().scrollable(true))" + ".setMaxSearchSwipes(50)"
					+ ".scrollIntoView(new UiSelector().textContains(\"" + safe + "\"))";


			WebElement element = driver.findElement(AppiumBy.androidUIAutomator(uiScroll));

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
