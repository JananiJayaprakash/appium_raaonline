package BaseApi;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.RestAssured.given;

import org.testng.Assert;

public class Login_Api {
	public static String accessToken;
	public static int categoryId;
	public static int userId;
	public static String apiErrorMessage;
	public static int apiStatusCode;
	static {
		RestAssured.baseURI = "https://prodapi.raaonline.in/api/v1";
	}

	// Reusable Login Method
	public static String loginUser(String username, String password) {
		Response loginResponse = given().header("Content-Type", "application/json").body("{\n" + "  \"user_name\": \""
				+ username + "\",\n" + "  \"password\": \"" + password + "\",\n" + "  \"request_from\": \"mobile\",\n"
				+ "  \"device_id\": \"UE1A.230829.A000.A\",\n" + "  \"app_version\": \"8.2.7\",\n"
				+ "  \"device_token\": \"frOEELrQQf21o6mWhDpDLO:APA91bEZ5HaW17up5MAQPJlzSePzI_k8F1ClwgXTYGTrRCTNGEC_R4wn8QMVjrUykOzeCWX55dfzwcx1UrfkGyffVAjcJPEGlUKK6X1MMZGrJKe8sAw3abc\",\n"
				+ "  \"device_os\": \"android\",\n" + "  \"device_name\": \"Testing\"\n" + "}").when()
				.post("/auth/login");

		apiStatusCode = loginResponse.getStatusCode();
		System.out.println("API Status Code: " + apiStatusCode);
		System.out.println("Response Body: " + loginResponse.getBody().asString());

		// If login fails, print error message
		if (apiStatusCode != 200) {
			String errorMessage = loginResponse.jsonPath().getString("message");
			System.out.println("❌ Login Failed: " + errorMessage);
			Assert.fail("Login failed with error: " + errorMessage);
		}

		JsonPath js = loginResponse.jsonPath();
		accessToken = js.getString("data.access_token");
		categoryId = js.getInt("data.category_id");
		userId = js.getInt("data.id");

//		if (overrideCategoryId != null) {
//			categoryId = overrideCategoryId;
//			System.out.println("🔹 Using local override Category ID: " + categoryId);
//		} else {
//			categoryId = js.getInt("data.category_id");
//			System.out.println("✅ Category ID from server: " + categoryId);
//		}
		categoryId = js.getInt("data.category_id");
		System.out.println("✅ Access Token saved: " + accessToken);
		System.out.println("✅ Category ID saved: " + categoryId);
		System.out.println("✅ API User ID: " + userId);
		return accessToken;

	}

}
