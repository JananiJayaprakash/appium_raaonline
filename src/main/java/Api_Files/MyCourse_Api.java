package Api_Files;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import io.restassured.http.Method;
import io.restassured.response.Response;

public class MyCourse_Api extends Set_up {
	public static String Get_MycourseforUser() {
		accesstoken = AuthManager_Api.getUserToken();

		Response response = Set_up.sendRequest(Method.GET, "/courses/user/my-courses", null, false, null);

		System.out.println("API Response: " + response.getBody().asString());

		// Print response
		System.out.println("🔹 Response Body:");
		System.out.println(response.asPrettyString());

		// Basic validation
		int statusCode = response.getStatusCode();
		System.out.println("🔹 Status Code: " + statusCode);
		org.testng.Assert.assertEquals(statusCode, 200, "❌ Mycourse API failed!");
		return response.getBody().asString();
	}

	public static List<Integer> getPurchasedMcqIds() {

	    String apiResponse = Get_MycourseforUser();
	    JSONObject responseJson = new JSONObject(apiResponse);
	    JSONObject data = responseJson.getJSONObject("data");

	    List<Integer> purchasedMcqIds = new ArrayList<>();

	    if (!data.has("mcq_categories")) {
	        System.out.println("❌ No mcq_categories found!");
	        return purchasedMcqIds;
	    }

	    JSONArray mcqCategories = data.getJSONArray("mcq_categories");

	    System.out.println("MCQ Categories Count: " + mcqCategories.length());

	    for (int i = 0; i < mcqCategories.length(); i++) {

	        JSONObject category = mcqCategories.getJSONObject(i);

	        if (!category.has("mcq_category_infos")) continue;

	        JSONArray mcqInfos = category.getJSONArray("mcq_category_infos");

	        for (int j = 0; j < mcqInfos.length(); j++) {

	            JSONObject mcqInfo = mcqInfos.getJSONObject(j);

	            if (mcqInfo.has("mcq_id") && !mcqInfo.isNull("mcq_id")) {

	                int mcqId = mcqInfo.getInt("mcq_id");
	                purchasedMcqIds.add(mcqId);

	                System.out.println("✅ Found Purchased MCQ ID: " + mcqId);
	            }
	        }
	    }

	    System.out.println("Final Purchased MCQ List: " + purchasedMcqIds);

	    return purchasedMcqIds;
	}
}