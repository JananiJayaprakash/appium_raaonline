package Api_Files;

import java.util.HashMap;
import java.util.Map;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import io.restassured.http.Method;
import io.restassured.response.Response;

public class History_Api extends Set_up {
	public static String Get_HistoryforUser() {
		Map<String, String> queryParams = new HashMap<>();
		queryParams.put("sort_with", "updated_at");
		queryParams.put("sort_by", "1");

		accesstoken = AuthManager_Api.getUserToken();
		 System.out.println("🔹 Access Token Used: " + accesstoken);

		Response response = Set_up.sendRequest(Method.GET, "/videos/history", null, false, queryParams);

		System.out.println("API Response: " + response.getBody().asString());

		// Print response
		System.out.println("🔹 Response Body:");
		System.out.println(response.asPrettyString());

		// Basic validation
		int statusCode = response.getStatusCode();
		System.out.println("🔹 Status Code: " + statusCode);
		org.testng.Assert.assertEquals(statusCode, 200, "❌ History API failed!");
		return response.getBody().asString();
	}

}
