package Api_Files;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import io.restassured.response.Response;
import io.restassured.http.Method;

public class Search_Api extends Set_up {

	public void GetSearch() {
		// Wait for user input
		Scanner scanner = new Scanner(System.in);
		System.out.print("Please enter your search query: ");
		String queryValue = scanner.nextLine();
		scanner.close();

		// Create query params
		Map<String, String> queryParams = new HashMap<>();
		queryParams.put("query", queryValue);

		// Get token
		accesstoken = AuthManager_Api.getUserToken();

		// Send request
		Response response = Set_up.sendRequest(Method.GET, "/search", null, false, queryParams);

		// Print response
		System.out.println("🔹 Response Body:");
		System.out.println(response.asPrettyString());

		// Validation
		int statusCode = response.getStatusCode();
		System.out.println("🔹 Status Code: " + statusCode); 
		org.testng.Assert.assertEquals(statusCode, 200, "❌ Search API failed!");
	}
}
