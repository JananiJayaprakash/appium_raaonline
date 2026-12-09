package testsfiles;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseApi.LoginApi1;
import BaseClass.baseclass;
import Raaonline_2.RaaonlineProject.Loginpage;

public class LoginTest1 extends baseclass {

	@Test(priority = 1)
	public void HybridLoginTest() {

		System.out.println("🔹 Starting Hybrid Login Test");

		String username = "9952005810";
		String password = "123456";

		// ✅ STEP 2: UI Login (Only UI action)
		Loginpage loginPage = new Loginpage(driver);
		loginPage.enterUsername(username);
		loginPage.enterPassword(password);
		loginPage.clickLogin();

		// ✅ STEP 3: UI Validation
		Assert.assertTrue(loginPage.isLoginSuccessful(), "❌ Login failed – Home page not displayed");

		// ✅ STEP 4: Use API Data
		System.out.println("🎯 Category ID used in UI Test: " + LoginApi1.categoryId);

		System.out.println("🎉 Hybrid Login Test PASSED");
	}
}
