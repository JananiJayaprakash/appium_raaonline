package Api_Files;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import io.restassured.response.Response;
import io.restassured.http.Method;

public class Search_Api extends Set_up {

	public static Map<String, String> GetSearch(int categoryId) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Please enter your search query: ");
		String queryValue = scanner.nextLine();
		scanner.close();

		Map<String, String> queryParams = new HashMap<>();
		queryParams.put("query", queryValue);
		queryParams.put("filter_value", String.valueOf(categoryId));

		accesstoken = AuthManager_Api.getUserToken();

		Response response = Set_up.sendRequest(Method.GET, "/search", null, false, queryParams);

		System.out.println("🔹 Response Body:");
		System.out.println(response.asPrettyString());

		int statusCode = response.getStatusCode();
		System.out.println("🔹 Status Code: " + statusCode);
		org.testng.Assert.assertEquals(statusCode, 200, "❌ Search API failed!");

		// ✅ Return both query + response
		Map<String, String> result = new HashMap<>();
		result.put("query", queryValue); // what user typed in console
		result.put("response", response.getBody().asString());
		return result;
	}
}