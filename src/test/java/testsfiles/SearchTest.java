package testsfiles;

import java.util.Map;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import Api_Files.Search_Api;
import BaseClass.baseclassnew;

import Raaonline_2.RaaonlineProject.SearchPage;
import UtilsClasses.ConfigManager;

public class SearchTest extends baseclassnew {

    @Test(priority = 3)
    public void Search() {

        System.out.println("🔹 Starting Search Test");
        int categoryId = ConfigManager.loadCategoryId();
        System.out.println("Category ID for Search: " + categoryId);

        SearchPage Search = new SearchPage(driver);
        System.out.println("Click & Navigate Search Page");
        Search.SearchIcon();

        // STEP 1 — API call (user types query in console)
        Map<String, String> apiResult = Search_Api.GetSearch(categoryId);
        String queryValue = apiResult.get("query");   // ✅ get what user typed
        String apiResponse = apiResult.get("response");

        // STEP 2 — Type that SAME query into UI search field
        System.out.println("🔹 Typing in UI: " + queryValue);
        Search.enterSearchQuery(queryValue);  // ✅ reflects in search bar

        // STEP 3 — Validate API response
        JSONObject responseJson = new JSONObject(apiResponse);
        if (!responseJson.has("data")) {
            System.err.println("❌ API response missing 'data' array!");
            Assert.fail("Invalid API response");
        }

        System.out.println("✅ Test Passed!");
    }
}
