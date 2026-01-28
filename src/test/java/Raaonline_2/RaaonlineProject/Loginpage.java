package Raaonline_2.RaaonlineProject;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import UtilsClasses.BaseAction;

public class Loginpage extends BaseAction {

	// Locators
	private By usernameField = AppiumBy.androidUIAutomator("new UiSelector().text(\"Enter your email or phone no\")");
	private By passwordField = AppiumBy.androidUIAutomator("new UiSelector().text(\"Enter your password\")");
	private By loginButton = AppiumBy.accessibilityId("Login");
	private By homeElement = AppiumBy.accessibilityId("Home");
	

	// Constructor
	public Loginpage(AppiumDriver driver) {
		super(driver);
	}

	// Actions
	public void enterUsername(String username) {
		System.out.println("Entering Username: " + username);
		type(usernameField, username);
	}

	public void enterPassword(String password) {
		System.out.println("Entering Password");
		type(passwordField, password);
		hideKeyboard();
	}

	public void clickLogin() {
		System.out.println("Clicking Login");
		click(loginButton);
	}

	
	public boolean isLoginSuccessful() {
		try {
			return waitForVisible(homeElement).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public void clearAllFields() {
		// TODO Auto-generated method stub
		
	}


}
