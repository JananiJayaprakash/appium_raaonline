package Api_Files;

import java.util.HashMap;
import java.util.Map;

import BaseApi.AuthManager_Api;
import BaseApi.Login_Api;
import BaseApi.Set_up;
import io.restassured.http.Method;
import io.restassured.response.Response;

public class LatestRelease_Api extends Set_up {
    static int userId = Login_Api.userId;

    public static String Get_LatestReleasesforUser(int categoryId) {

        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("filter_key", "category_id");
        queryParams.put("filter_value", String.valueOf(categoryId));

        accesstoken = AuthManager_Api.getUserToken();

        Response response = Set_up.sendRequest(Method.GET, "/latest-releases/user", null, false, queryParams);

        System.out.println("🔹 Response Body:");
        System.out.println(response.asPrettyString());

        int statusCode = response.getStatusCode();
        System.out.println("🔹 Status Code: " + statusCode);
        org.testng.Assert.assertEquals(statusCode, 200, "❌ LatestReleases API failed!");

        return response.getBody().asString();
    }
}

