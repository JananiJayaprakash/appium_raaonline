package Api_Files;

import java.util.HashMap;
import java.util.Map;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import io.restassured.http.Method;
import io.restassured.response.Response;

public class EbookCategory_Api extends Set_up {
	public static int categoryId;

	public static String Get_EbookcategoryforUser(int categoryId) {
		Map<String, String> queryParams = new HashMap<>();
		queryParams.put("filter_key", "status");
		queryParams.put("filter_value", "true");
		queryParams.put("sort_with", "updated_at");
		queryParams.put("sort_by", "1");

		accesstoken = AuthManager_Api.getUserToken();

		Response response = Set_up.sendRequest(Method.GET, "/ebook-categories/" + categoryId + "/user", null, false,
				queryParams);

		System.out.println("API Response: " + response.getBody().asString());

		// Print response
		System.out.println("🔹 Response Body:");
		System.out.println(response.asPrettyString());

		// Basic validation
		int statusCode = response.getStatusCode();
		System.out.println("🔹 Status Code: " + statusCode);
		org.testng.Assert.assertEquals(statusCode, 200, "❌ ebook-categories API failed!");
		return response.getBody().asString();
	}

}
