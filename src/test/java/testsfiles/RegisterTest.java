package testsfiles;

import io.appium.java_client.AppiumBy;
import io.restassured.response.Response;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Api_Files.RegisterApi;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.RegisterPage;

import java.time.Duration;

public class RegisterTest extends baseclassnew {

	@Test
	public void testHybridRegister() throws Exception {
		// Step 1: API Registration
		System.out.println("🔹 Creating user via API");
		String username = "jananiprakash233@gmail.com";
		String phone = "9952005810";
		String password = "123456";

		Response apiResponse = RegisterApi.registerUser(username, phone, password);
		System.out.println("API Response: " + apiResponse);

		// Step 2: UI Registration Flow
		RegisterPage register = new RegisterPage(driver);
		System.out.println("🔹 Starting UI Registration");

		register.createAccount();
		register.ChooseYourAccount();
        register.ClickContinue();
//		register.enterFirstName("Janani");
//		register.enterLastName("Jayaprakash");
//		register.enterEmail(username);
		register.enterPhone(phone);
		register.enterPassword(password);
		register.clickNext();

		// OTP Verification (Auto-read simulation)
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(60));
		register.clickContinue();

		try {
			WebElement homeElement = wait1.until(ExpectedConditions.visibilityOfElementLocated(
					AppiumBy.androidUIAutomator("new UiSelector().text(\"Select your education level\")")));

			if (homeElement.isDisplayed()) {
				System.out.println("✅ OTP auto-verification successful, navigated to Education details page");
			}
		} catch (Exception e) {
			System.out.println("❌ OTP auto-verification failed or Education details page not loaded.");
			Assert.fail("OTP verification failed");
		}

		// Fill Education Details
		register.scrollAndClick("MD/MS/DNB");
		Thread.sleep(1000);
		register.scrollAndClick("Anesthesia & Critical care");

		register.clickSubmit();
		Thread.sleep(1000);

		System.out.println("✅ Registration flow completed successfully (UI)");

		// Step 3: API Verification after Registration
		System.out.println("🔹 Verifying user status via API");
		String status = RegisterApi.getUserStatus(username);
		Assert.assertEquals(status, "active", "User status mismatch after registration!");

		System.out.println("🎉 Hybrid Registration Test Completed Successfully!");
	}
}
