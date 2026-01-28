package UtilsClasses;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.HidesKeyboard;

public class BaseAction {
	protected AppiumDriver driver;
	protected WebDriverWait wait;

	public BaseAction(AppiumDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public WebElement waitForVisible(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public WebElement waitForClickable(By locator) {
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	public void click(By locator) {
		waitForClickable(locator).click();
	}

//	public void type(By locator, String text) {
//		waitForVisible(locator).sendKeys(text);
//	}

	public void type(By locator, String text) {
		WebElement element = waitForVisible(locator);
		element.click();
		element.clear(); // ✅ Best for Android
		element.sendKeys(text);
	}

	public void clear(By locator) {
		WebElement element = waitForVisible(locator);
		element.click();
		element.clear();
	}

	public void hideKeyboard() {
		try {
			((HidesKeyboard) driver).hideKeyboard();
		} catch (Exception ignored) {
		}
	}

	public void scrollAndClick(String visibleText) {
		String uiSelector = "new UiScrollable(new UiSelector().scrollable(true))"
				+ ".scrollIntoView(new UiSelector().text(\"" + visibleText + "\"))";

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		// Alternate to MobileBy → just use By with "AndroidUIAutomator"
		WebElement element = wait
				.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.androidUIAutomator(uiSelector)));

		element.click();
	}

	public void scrollAndClickByText(String visibleText) {
		String uiSelector = "new UiScrollable(new UiSelector().scrollable(true))" + ".setAsHorizontalList()"
				+ ".scrollIntoView(new UiSelector().text(\"" + visibleText + "\"))";

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement element = wait
				.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.androidUIAutomator(uiSelector)));

		element.click();
	}
	
	public String getAttribute(By locator, String attribute) {
	    return waitForVisible(locator).getAttribute(attribute);
	}


}
