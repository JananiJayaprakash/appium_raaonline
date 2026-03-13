package Api_Files;

import java.util.HashMap;
import java.util.Map;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class McqCategory_Api extends Set_up {
	public static int categoryId;
	public static int McqId;

	public static String Get_McqcategoryforUser(int categoryId) {
		Map<String, String> queryParams = new HashMap<>();
		queryParams.put("sort_with", "display_order_id");
		queryParams.put("sort_by", "1");
		queryParams.put("filter_key", "category_id,status");
		queryParams.put("filter_value", categoryId + ",true");

		accesstoken = AuthManager_Api.getUserToken();

		Response response = Set_up.sendRequest(Method.GET, "/mcq-categories/" + categoryId + "/user", null, false,
				queryParams);

//		System.out.println("API Response: " + response.getBody().asString());

		// Print response
		System.out.println("🔹 Response Body:");
		System.out.println(response.asPrettyString());

		// Basic validation
		int statusCode = response.getStatusCode();
		System.out.println("🔹 Status Code: " + statusCode);

		org.testng.Assert.assertEquals(statusCode, 200, "❌ Mcq's-categories API failed!");
		JsonPath js = response.jsonPath();
		McqId = js.getInt("data[0].mcqs[0].id");
		System.out.println("Mcq Id:" + McqId);

		return response.getBody().asString();
	}

}
