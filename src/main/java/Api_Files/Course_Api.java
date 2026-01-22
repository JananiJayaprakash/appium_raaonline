package Api_Files;

import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import io.restassured.http.Method;
import io.restassured.response.Response;

public class Course_Api extends Set_up {

	public static JSONObject Get_CourseforUser(int categoryId) {
		 Map<String, String> queryParams = new HashMap<>();
		    queryParams.put("sort_by", "1");
		    queryParams.put("sort_with", "display_order_id");
		accesstoken = AuthManager_Api.getUserToken();

		Response response = Set_up.sendRequest(Method.GET, "/sub-categories/"+categoryId+"/user", null, false, queryParams);

		System.out.println("🔹 Response Body:");
		System.out.println(response.asPrettyString());

		int statusCode = response.getStatusCode();
		org.testng.Assert.assertEquals(statusCode, 200, "❌ Course API failed!");

		// Convert to JSON
		JSONObject jsonResponse = new JSONObject(response.getBody().asString());
		return jsonResponse;
	}
}
