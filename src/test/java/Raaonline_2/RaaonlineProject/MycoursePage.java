package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class MycoursePage extends BaseAction{
	private By NavigateToMycourse = AppiumBy.accessibilityId("My Courses, Learning Hub");

	public MycoursePage(AppiumDriver driver) {
		super(driver);
	}
	
	public void NavigateToMycoursePage() {
		System.out.println("Navigating to My Course Page");
		click(NavigateToMycourse);
	}
	
	public boolean issubcategorynameDisplayed(String subcategoryname) {
		try {
			WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(
					AppiumBy.androidUIAutomator("new UiSelector().textContains(\"" + subcategoryname + "\")")));
			return element.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
	
	 public String getUIExpiryDate() {
	        WebElement expiryElement = driver.findElement(AppiumBy.androidUIAutomator(
	            "new UiSelector().textContains(\"Valid until\")"
	        ));
	        String fullText = expiryElement.getText(); // Example: "Valid until 16 Oct 2026"

	        return fullText.replace("Valid until ", "").trim(); // Returns "16 Oct 2026"
	    }
	

}
