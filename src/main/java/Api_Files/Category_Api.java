package Api_Files;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;

import BaseApi.AuthManager_Api;
import BaseApi.Login_Api;
import BaseApi.Set_up;
import io.restassured.http.Method;
import io.restassured.response.Response;

public class Category_Api extends Set_up {

	public static String getCategoryForUser(int categoryId) {

		Map<String, String> queryParams = new HashMap<>();
		queryParams.put("sort_by", "1");
		queryParams.put("sort_with", "display_order_id");
		queryParams.put("filter_key", "status");
		queryParams.put("filter_value", "true");
		queryParams.put("category_id", String.valueOf(Login_Api.categoryId));

		accesstoken = AuthManager_Api.getUserToken();

		Response response = Set_up.sendRequest(Method.GET, "/categories/user", null, false, queryParams);

		System.out.println("API Response: " + response.getBody().asString());

		System.out.println("🔹 Category API Response:");
        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200, "❌ Category API failed");

		List<Map<String, Object>> categories = response.jsonPath().getList("data");

		for (Map<String, Object> category : categories) {
			int id = (int) category.get("id");
			if (id == categoryId) {
				String name = category.get("name").toString();
				System.out.println("✅ Matched Category: " + name);
				return name;
			}
		}

		throw new RuntimeException("❌ Category ID not found in API: " + categoryId);
	}

}
