package BaseApi;

import java.util.List;
import java.util.Map;

import UtilsClasses.ConfigReader;

public class AuthManager_Api {
	private static String userToken;
	private static String adminToken;

	public static String getUserToken() {
		if (userToken == null || isTokenExpired(userToken)) {
			// Pass correct user login credentials
			List<Map<String, String>> users = ConfigReader.getAllUsers();

			for (Map<String, String> user : users) {

				String username = user.get("username");
				String password = user.get("password");
				userToken = Login_Api.loginUser(username, password);
			}

//			userToken = Login_Api.loginUser("6383317837", "123456");//ogin_Api.categoryId
		}
		return userToken;
	}

	public static String getAdminToken() {
		if (adminToken == null || isTokenExpired(adminToken)) {
			Admin_login login = new Admin_login();
			login.Post_AdminLogin();
			adminToken = Admin_login.Admin_accessToken;
		}
		return adminToken;
	}

	private static boolean isTokenExpired(String token) {
		// later you can implement token expiry validation
		return false;
	}

}
