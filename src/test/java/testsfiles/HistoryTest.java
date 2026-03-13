package testsfiles;

import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Api_Files.History_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.HistoryPage;

public class HistoryTest extends baseclassnew {

	@Test(priority = 2)
	public void History() throws InterruptedException {

		HistoryPage historyPage = new HistoryPage(driver);
		historyPage.NavigateToHistoryPage();

		String apiResponse = History_Api.Get_HistoryforUser();
		JSONObject responseJson = new JSONObject(apiResponse);
		JSONArray historyData = responseJson.getJSONArray("data");

		for (int i = 0; i < historyData.length(); i++) {

			JSONObject item = historyData.getJSONObject(i);

			if (item.has("video")) {

				JSONObject videoObj = item.getJSONObject("video");
				if (videoObj.has("name") && item.has("progress")) {

					String apiVideoName = videoObj.getString("name").trim();
					System.out.println("🔹 Expected AccessibilityId: " + apiVideoName);

					// ✅ CALL UI SCROLL METHOD
					WebElement videoElement = historyPage.scrollToVideoByName(apiVideoName);

					if (videoElement == null) {
						System.out.println("❌ NOT FOUND in UI: " + apiVideoName);
						continue;
					}
					

				}
			}
		}
	}
}
