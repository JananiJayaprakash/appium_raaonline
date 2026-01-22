package Raaonline_2.RaaonlineProject;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class InstructorsPage extends BaseAction {

	private AppiumDriver driver;
	private By navigateToInstructors = AppiumBy.accessibilityId("Instructors");

	public InstructorsPage(AppiumDriver driver) {
		super(driver);
		this.driver = driver;
	}

	public void openInstructorPage() {
		System.out.println("Navigating to Instructor Page...");
		driver.findElement(navigateToInstructors).click();
	}

	// Scroll until text is visible
	public boolean scrollToText(String text) {
		try {
//			String uiScroll = "new UiScrollable(new UiSelector().scrollable(true))"
//					+ ".scrollIntoView(new UiSelector().textContains(\"" + text + "\"))";
			
			String uiScroll = "new UiScrollable(new UiSelector().scrollable(true))" + ".setMaxSearchSwipes(50)"
					+ ".scrollIntoView(new UiSelector().textContains(\"" + text + "\"))";

			driver.findElement(AppiumBy.androidUIAutomator(uiScroll));
			return true;

		} catch (Exception e) {
			return false;
		}
	}

	// Fetch **all visible instructors** on the screen
	public List<String> getVisibleInstructorNames() {
		List<String> names = new ArrayList<>();

		List<WebElement> elements = driver.findElements(By.xpath("//*[contains(@resource-id,'instructor')]"));

		for (WebElement el : elements) {
			names.add(el.getText().trim());
		}
		return names;
	}

	// Scroll full page and capture ALL instructors
	public List<String> getAllInstructorsFromUI() {
		List<String> allNames = new ArrayList<>();
		String lastElement = "";

		while (true) {
			List<String> currentNames = getVisibleInstructorNames();

			for (String name : currentNames) {
				if (!allNames.contains(name)) {
					allNames.add(name);
				}
			}

			// Get last element text to detect end of list
			String newLast = currentNames.size() > 0 ? currentNames.get(currentNames.size() - 1) : "";

			// If last element didn't change → end of list
			if (newLast.equals(lastElement)) {
				break;
			}

			lastElement = newLast;

			// Scroll small amount
			int startX = driver.manage().window().getSize().width / 2;
			int startY = (int) (driver.manage().window().getSize().height * 0.8);
			int endY = (int) (driver.manage().window().getSize().height * 0.3);

			PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
			Sequence swipe = new Sequence(finger, 1);
			// Move finger to start position
			swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));

			// Finger touches screen
			swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

			// Move finger to end position (slow swipe)
			swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), // slower = visible
					PointerInput.Origin.viewport(), startX, endY));

			// Finger release
			swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

			driver.perform(List.of(swipe));
		}
		return allNames;
	}

	// Validate instructors from API
	public List<String> validateInstructorList(List<String> apiList) {

		List<String> missing = new ArrayList<>();

		for (String instructor : apiList) {

			System.out.println("Checking: " + instructor);

			boolean found = scrollToText(instructor);

			if (!found) {
				missing.add(instructor);
				System.out.println("❌ Not Found: " + instructor);
			} else {
				System.out.println("✅ Found: " + instructor);
			}
		}

		return missing;
	}

}
