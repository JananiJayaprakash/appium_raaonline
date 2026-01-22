package Api_Files;

import java.util.HashMap;
import java.util.Map;

import BaseApi.AuthManager_Api;
import BaseApi.Login_Api;
import BaseApi.Set_up;
import io.restassured.http.Method;
import io.restassured.response.Response;

public class Instructors_Api extends Set_up {
	public static String Get_InstructorsforUser() {
		Map<String, String> queryParams = new HashMap<>();
		queryParams.put("filter_key", "category_id");
		queryParams.put("filter_value", String.valueOf(Login_Api.categoryId));

		accesstoken = AuthManager_Api.getUserToken();

		Response response = Set_up.sendRequest(Method.GET, "/instructors/user", null, false, queryParams);

		System.out.println("API Response: " + response.getBody().asString());

		// Print response
		System.out.println("🔹 Response Body:");
		System.out.println(response.asPrettyString());

		// Basic validation
		int statusCode = response.getStatusCode();
		System.out.println("🔹 Status Code: " + statusCode);
		org.testng.Assert.assertEquals(statusCode, 200, "❌ Instructor API failed!");
		return response.getBody().asString();
	}

}
