package testsfiles;

import org.testng.annotations.Test;

import Api_Files.FreeVideos_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.FreeVideosPage;
import UtilsClasses.ConfigManager;

import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;

public class FreeVideosTest extends baseclassnew {

	@Test(priority = 2)
	public void validateFreeVideosFromAPIInUI() {
		System.out.println("🔹 Starting Free videos Test");
		int categoryId = ConfigManager.loadCategoryId();
		
		FreeVideosPage freeVideoPage = new FreeVideosPage(driver);
		freeVideoPage.navigateToFreeVideos();

		// Step 2️⃣ — Call API
		FreeVideos_Api api = new FreeVideos_Api();
		String apiResponse = api.GetFreeVideosForUser(categoryId);

		JSONObject responseJson = new JSONObject(apiResponse);
		JSONArray dataArray = responseJson.getJSONArray("data");

		// Step 3️⃣ — Iterate each category
		for (int i = 0; i < dataArray.length(); i++) {
			JSONObject dataObj = dataArray.getJSONObject(i);

			// Extract subcategory (category title)
			String categoryName = dataObj.getJSONObject("sub_category").getString("name");
			System.out.println("\n📂 Category: " + categoryName);

			// Extract all videos under this category
			if (dataObj.has("videos")) {
				JSONArray videosArray = dataObj.getJSONArray("videos");

				for (int j = 0; j < videosArray.length(); j++) {
					JSONObject videoObj = videosArray.getJSONObject(j);

					if (videoObj.has("name")) {
						String apiVideoName = videoObj.getString("name").trim();
						System.out.println("🎬 Checking: " + apiVideoName);

						// Step 4️⃣ — Check video presence in UI
						WebElement videoElement = freeVideoPage.getVideoElementByName(apiVideoName);
						assert videoElement != null : "❌ Video not found in UI: " + apiVideoName;
					}
				}
			}
		}
	}
}