package testsfiles;

import org.testng.annotations.Test;

import BaseApi.Login_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.Loginpage;

public class LoginTest extends baseclassnew {
	@Test(priority = 1)
	public void HybridLoginTest() {
		// Step 1: API Login
		System.out.println("🔹 Creating user via API");
		String username = "6383317837";
		String password = "123456";

//		int storedCategoryId = ConfigManager.loadCategoryId();

		// Call Rest Assured API (Your Post_Login equivalent)
		Login_Api.loginUser(username, password);

		System.out.println("API Access Token: " + Login_Api.accessToken);
		System.out.println("API Category ID: " + Login_Api.categoryId);
		System.out.println("API User ID: " + Login_Api.userId);

		// Step 2: UI Registration Flow
		Loginpage Login = new Loginpage(driver);
		System.out.println("🔹 Starting UI login");

		Login.enterUsername(username);
		Login.enterPassword(password);
		Login.clickLogin();

		if (Login_Api.apiStatusCode == 200) {
			System.out.println("🎉 Login Successful → Navigated to Home Page");
		} else {
			System.out.println("❌ API Login failed: " + Login_Api.apiErrorMessage);
		}

	}
}