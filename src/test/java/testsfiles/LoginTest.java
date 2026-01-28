package testsfiles;

import org.testng.annotations.Test;

import BaseApi.Login_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.Loginpage;
import UtilsClasses.ConfigReader;

import java.util.List;
import java.util.Map;

public class LoginTest extends baseclassnew {

	@Test(priority = 1)
	public void HybridLoginTest() {

		List<Map<String, String>> users = ConfigReader.getAllUsers();
		Loginpage loginPage = new Loginpage(driver);

		for (Map<String, String> user : users) {

			String username = user.get("username");
			String password = user.get("password");

			System.out.println("🔹 Trying login for: " + username);

			try {

				Login_Api.loginUser(username, password);
				loginPage.enterUsername(username);
				loginPage.enterPassword(password);
				loginPage.clickLogin();

				// Step 2: Check Result
				if (Login_Api.apiStatusCode == 200) {
					System.out.println("🎉 Login Successful → Home Page loaded for " + username);
				} else {
					System.out.println("❌ Login failed for " + username + ": " + Login_Api.apiErrorMessage);
				}

			} catch (Exception e) {
				System.out.println("❌ Login failed for " + username + ": " + e.getMessage());
			}
		}
	}
}
