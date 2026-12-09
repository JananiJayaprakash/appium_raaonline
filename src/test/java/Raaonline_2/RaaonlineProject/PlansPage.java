package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import java.util.Arrays;

public class PlansPage extends BaseAction {

	private By selectProfile = AppiumBy.accessibilityId("JP");
	private By navigateToPlans = AppiumBy.androidUIAutomator("new UiSelector().text(\"View Plans\")");
	private By navigateToMycourse = AppiumBy.androidUIAutomator("new UiSelector().text(\"Go to My Courses\")");

	private AppiumDriver driver;
	private WebDriverWait wait;

	public PlansPage(AppiumDriver driver) {
		super(driver);
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	// Navigate to Profile Page
	public void navigateToProfilePage() {
		System.out.println("Navigating to Profile page");
		click(selectProfile);
	}

	// Navigate to Plans Page
	public void navigateToPlansPage() {
		System.out.println("Navigating to Plans page");
		click(navigateToPlans);
	}

	public void NavigateToMycoursePage() {
		System.out.println("Navigating to My course page");
		click(navigateToMycourse);
	}

	// Check if a plan is visible on screen
	public boolean isPlanDisplayed(String planName) {
		try {
			WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(
					AppiumBy.androidUIAutomator("new UiSelector().textContains(\"" + planName + "\")")));
			return element.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	// Horizontal swipe until the plan is found (modern W3C Actions)
	public void horizontalSwipeToElement(String planName) {
		int maxSwipes = 3; // Prevent infinite loop
		boolean found = false;

		int screenWidth = driver.manage().window().getSize().width;
		int screenHeight = driver.manage().window().getSize().height;

		int startX = (int) (screenWidth * 0.8);
		int endX = (int) (screenWidth * 0.2);
		int y = (int) (screenHeight * 0.5);

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

		for (int i = 0; i < maxSwipes; i++) {
			try {
				WebElement element = driver.findElement(
						AppiumBy.androidUIAutomator("new UiSelector().textContains(\"" + planName + "\")"));
				element.click();
				System.out.println("✅ Found and clicked: " + planName);
				found = true;
				break;
			} catch (Exception e) {
				System.out.println("🔹 Swiping left (Attempt " + (i + 1) + ")");

				Sequence swipe = new Sequence(finger, 1);
				swipe.addAction(
						finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), startX, y));
				swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
				swipe.addAction(
						finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), endX, y));
				swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

				driver.perform(Arrays.asList(swipe));
			}
		}

		if (!found) {
			System.err.println("❌ Element not found after " + maxSwipes + " swipes: " + planName);
		}
	}

	public void clickPayButtonByPrice(String offerPrice) {
		try {
			// Remove decimal if exists
			String priceText = offerPrice.contains(".") ? offerPrice.split("\\.")[0] : offerPrice;

			// Dynamic locator
			By payButtonLocator = AppiumBy
					.androidUIAutomator("new UiSelector().textContains(\"Pay ₹ " + priceText + "\")");

			System.out.println("Looking for Pay button: Pay ₹" + priceText);

			// Click using BaseAction's click method
			click(payButtonLocator);

			System.out.println("✅ Clicked Pay button with offer price: ₹" + priceText);
		} catch (Exception e) {
			System.err.println("❌ Pay button not found with offer price: ₹" + offerPrice);
			e.printStackTrace();
		}
	}

}
