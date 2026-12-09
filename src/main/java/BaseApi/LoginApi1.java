package BaseApi;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

public class LoginApi1 {

	public static int categoryId;
	public static String accessToken;
	public static int userId;

	static {
		RestAssured.baseURI = "https://prodapi.raaonline.in/api/v1";
	}

	public static void validateLoginResponse(String responseBody, int statusCode) {

		// Status code validation
		Assert.assertEquals(statusCode, 200, "❌ Login API status code mismatch");

		JsonPath js = new JsonPath(responseBody);

		// Mandatory fields validation
		Assert.assertNotNull(js.getString("data.access_token"), "❌ Access token is null");
		Assert.assertNotNull(js.getInt("data.id"), "❌ User ID is null");
		Assert.assertNotNull(js.getInt("data.category_id"), "❌ Category ID is null");

		// Optional validations
		Assert.assertEquals(js.getString("message"), "Login successful");

		System.out.println("✅ API Login response validated successfully");
	}
}