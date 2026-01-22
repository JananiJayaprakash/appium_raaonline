package Api_Files;

import BaseApi.AuthManager_Api;
import BaseApi.Login_Api;
import BaseApi.Set_up;
import io.restassured.http.Method;
import io.restassured.response.Response;

public class Bookmarks_Api extends Set_up {
	static int userId = Login_Api.userId;

	public static String Get_bookmarksforUser() {

		accesstoken = AuthManager_Api.getUserToken();

		Response response = Set_up.sendRequest(Method.GET, "/bookmarks/" + userId + "/user", null, false, null);

		System.out.println("API Response: " + response.getBody().asString());

		// Print response
		System.out.println("🔹 Response Body:");
		System.out.println(response.asPrettyString());

		// Basic validation
		int statusCode = response.getStatusCode();
		System.out.println("🔹 Status Code: " + statusCode);
		org.testng.Assert.assertEquals(statusCode, 200, "❌ Bookmarks API failed!");
		return response.getBody().asString();
	}

}
