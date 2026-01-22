package Api_Files;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.http.Method;
import java.util.*;
import org.testng.Assert;

import BaseApi.AuthManager_Api;
import BaseApi.Login_Api;
import BaseApi.Set_up;

public class FreeVideos_Api extends Set_up {

	public String GetFreeVideosForUser() {

		// Step 1: Prepare query parameters
		Map<String, String> queryParams = new HashMap<>();
		queryParams.put("filter_key", "category_id");
		queryParams.put("filter_value", String.valueOf(Login_Api.categoryId));

		// Step 2: Get Access Token
		accesstoken = AuthManager_Api.getUserToken();

		// Step 3: Send API request
		Response response = Set_up.sendRequest(Method.GET, "/free-videos/user", null, false, queryParams);

		System.out.println("🔹 API Response:\n" + response.asPrettyString());

		// Step 4: Validate Status Code
		int statusCode = response.getStatusCode();
		System.out.println("🔹 Status Code: " + statusCode);
		Assert.assertEquals(statusCode, 200, "❌ Free Videos API failed!");

		// Step 5: Parse Response
		JsonPath jsonPath = response.jsonPath();

		Map<String, Object> subCategory = jsonPath.getMap("data[0].sub_category");
		System.out.println("\n🔹 Extracted SubCategory:");
		if (subCategory != null) {
			System.out.println("Name: " + subCategory.get("name"));
		} else {
			System.out.println("⚠️ No subcategory found in response");
		}

		// ✅ Extract Videos list
		List<Map<String, Object>> videos = jsonPath.getList("data[0].videos");
		System.out.println("\n🔹 Extracted Videos:");
		if (videos != null) {
			for (Map<String, Object> video : videos) {
				System.out.println("Name: " + video.get("name"));
				System.out.println("Duration: " + video.get("duration"));
			}
		} else {
			System.out.println("⚠️ No videos found in response");
		}
		return response.getBody().asString();
	}
}
