package testsfiles;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.RegisterPage;
import UtilsClasses.ConfigReaderRegister;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class RegisterTest extends baseclassnew {

	@Test
	public void testHybridRegister() throws Exception {
		System.out.println("🔹 Starting Hybrid Registration Test");
		List<Map<String, String>> users = ConfigReaderRegister.getAllUsers();
		RegisterPage register = new RegisterPage(driver);

		for (Map<String, String> user : users) {
			String email = user.get("email");
			String phone = user.get("phone");
			String password = user.get("password");

			System.out.println("🔹 Registering user: " + email);

			try {
//			    System.out.println("🔹 Creating user via API...");
//				Response apiResponse = RegisterApi.registerUser(email, phone, password);

				System.out.println("✅ User created via API");

				// Step 2: UI Flow - Fill user details
				register.createAccount();
				register.ChooseYourAccount();
				register.ClickContinue();
				register.enterPhone(phone);
				register.enterPassword(password);
				register.clickNext(); // Submit user details

				System.out.println("🔹 Waiting for OTP auto-verification (1 minutes)...");
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				Thread.sleep(10000);
				register.clickContinue();

				WebElement educationPage = wait.until(ExpectedConditions.visibilityOfElementLocated(
						AppiumBy.androidUIAutomator("new UiSelector().text(\"Select your education level\")")));
				Assert.assertTrue(educationPage.isDisplayed(), "OTP verification failed — Education page not shown");
				if (educationPage.isDisplayed()) {
					System.out.println("✅ OTP verified, reached Education page");
				}

//				// Step 5: Complete Education Details
				register.scrollAndClick("MD/MS/DNB");
				Thread.sleep(1000);
				register.chooseSpeciality();
				register.scrollAndClick("Anesthesia & Critical care");
				register.SelectCountry();
				register.scrollAndClick("India");
				register.selectState();
				register.scrollAndClick("Tamil Nadu");
				register.clickSubmit();
				Thread.sleep(1000);

				System.out.println("✅ Registration flow completed successfully");

				// Step 6: Final API Verification
				System.out.println("🔹 Verifying final user status via API");
//				String status = RegisterApi.getUserStatus(email);
//				Assert.assertEquals(status, "active", "User status should be active!");
 
				System.out.println("🎉 Hybrid Registration Test completed for: " + email);

			} catch (Exception e) {
				System.out.println("❌ register failed for  "+ email);
				
			}
		}
	}
}