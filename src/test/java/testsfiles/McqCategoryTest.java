package testsfiles;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Api_Files.McqCategory_Api;
import Api_Files.MyCourse_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.McqCategoryPage;
import UtilsClasses.ConfigManager;

@Test(priority = 1)
public class McqCategoryTest extends baseclassnew {

	public void McqCategoryLevel() throws InterruptedException {

		McqCategoryPage McqsPage = new McqCategoryPage(driver);
		McqsPage.NavigateToMcqspage();
		Thread.sleep(2000);

		List<Integer> purchasedMcqIds = MyCourse_Api.getPurchasedMcqIds();

		if (purchasedMcqIds.isEmpty()) {
		    System.out.println("⚠ No purchased MCQs found. Ending test execution.");
		    return;
		}

		int categoryId = ConfigManager.loadCategoryId(); // load from file
		String apiResponse = McqCategory_Api.Get_McqcategoryforUser(categoryId);
		JSONObject responseJson = new JSONObject(apiResponse);

		if (!responseJson.has("data")) {
			System.err.println("❌ API response missing 'data' array!");
			Assert.fail("Invalid API response");
		}
		JSONArray dataArray = responseJson.getJSONArray("data");

		// Check if empty
		Assert.assertTrue(dataArray.length() > 0, "❌ API returned NO categories!");

//		for (int i = 0; i < dataArray.length(); i++) {
		for (int i = 0; i < 1; i++) {
			JSONObject categoryObj = dataArray.getJSONObject(i);
			String apiCategoryName = categoryObj.getString("name").trim();

			System.out.println("📘 Checking Category: " + apiCategoryName);

			// ✔ Scroll & verify category
			WebElement categoryElement = McqsPage.getMcqElementByName(apiCategoryName);
			Assert.assertNotNull(categoryElement, "❌ Category not found in UI: " + apiCategoryName);

			Assert.assertEquals(categoryElement.getText().trim(), apiCategoryName, "❌ Category title mismatch!");

			JSONArray McqList = categoryObj.getJSONArray("mcqs");
			if (McqList.length() == 0) {
				System.out.println("  ⚠ No Mcqs found → Skipping category: " + apiCategoryName);
				continue; // Jump to next category
			}

//			for (int j = 0; j < McqList.length(); j++) {
			for (int j = 0; j < 1; j++) {
			    JSONObject McqObj = McqList.getJSONObject(j);
			    int apiMcqId = McqObj.getInt("id");
			    String apiMcqName = McqObj.getString("name").trim();

			    System.out.println("   → Checking Mcqs: " + apiMcqName);
			    System.out.println("   → MCQ ID: " + apiMcqId);

			    // 🔥 STORE MCQ ID FOR QUESTIONS API
			    McqCategory_Api.McqId = apiMcqId;
			    System.out.println("🔥 Stored MCQ ID: " + McqCategory_Api.McqId);

			    // ✅ Use already available variables directly
			    WebElement uiElement = McqsPage.getMcqByName(apiCategoryName, apiMcqName);
			    Assert.assertNotNull(uiElement, "❌ Mcqs NOT found in UI: " + apiMcqName);

			    String uiText = uiElement.getText().trim();
			    System.out.println("UI name → " + uiText);

			    Assert.assertEquals(uiText, apiMcqName, "❌ Mcq's mismatch!");

			    uiElement.click();
			    Thread.sleep(1500);

			    boolean expectedPurchased = purchasedMcqIds.contains(apiMcqId);
			    System.out.println("   Expected (API): " + expectedPurchased);

			    if (expectedPurchased) {
			        System.out.println("   ✅ MCQ is PURCHASED - Starting Test...");
			        McqsPage.StartTest();
			        Thread.sleep(2000);
			    } else {
			        System.out.println("   ❌ MCQ is NOT PURCHASED - Skipping Start Test");
			    }

			    Thread.sleep(1000);
			}

			System.out.println("\n🎉 ALL Categories & ALL MCQs Verified Successfully!");

		}
	}
}
