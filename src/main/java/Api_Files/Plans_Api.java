package Api_Files;

import java.util.HashMap;
import java.util.Map;

import BaseApi.AuthManager_Api;
import BaseApi.Login_Api;
import BaseApi.Set_up;
import io.restassured.http.Method;
import io.restassured.response.Response;

public class Plans_Api extends Set_up {

	public static String Get_PlansforUser() {
		int userId = Login_Api.userId;
		accesstoken = AuthManager_Api.getUserToken();

		Map<String, String> queryParams = new HashMap<>();
		queryParams.put("sort_by", "1");
		queryParams.put("sort_with", "display_order_id");
		queryParams.put("filter_key", "category_id");
		queryParams.put("filter_value", String.valueOf(Login_Api.categoryId));

		Response response = Set_up.sendRequest(Method.GET, "/plans/" + userId + "/user", null, false, queryParams);

		System.out.println("API Response: " + response.getBody().asString());

		// Print response
		System.out.println("🔹 Response Body:");
		System.out.println(response.asPrettyString());

		// Basic validation
		int statusCode = response.getStatusCode();
		System.out.println("🔹 Status Code: " + statusCode);
		org.testng.Assert.assertEquals(statusCode, 200, "❌ SubCategory API failed!");
		return response.getBody().asString();
	}

}
