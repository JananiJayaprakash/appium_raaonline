package testsfiles;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import Api_Files.Instructors_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.InstructorsPage;
import UtilsClasses.ConfigManager;

public class InstructorsTest extends baseclassnew {
//	public class InstructorsTest extends CategoryTest {
	@Test(priority = 3)
	public void Instructors() throws InterruptedException {

		System.out.println("🔹 Starting Instructor Test");
		int categoryId = ConfigManager.loadCategoryId();
		InstructorsPage Instructors = new InstructorsPage(driver);
		Instructors.openInstructorPage();

		Thread.sleep(2000); // wait for UI

		// STEP 1 — API response
		String apiResponse = Instructors_Api.Get_InstructorsforUser(categoryId);
		JSONObject responseJson = new JSONObject(apiResponse);

		if (!responseJson.has("data")) {
			System.err.println("❌ API response missing 'data' array!");
			Assert.fail("Invalid API response");
		}

		JSONArray instructorsData = responseJson.getJSONArray("data");

		// STEP 2 — Build List<String> from API
		List<String> apiInstructorNames = new ArrayList<>();

		for (int i = 0; i < instructorsData.length(); i++) {
			JSONObject item = instructorsData.getJSONObject(i);

			if (item.has("name")) {
				String apiName = item.getString("name").trim();
				apiInstructorNames.add(apiName);
			}
		}

		// STEP 3 — Call validateInstructorList(apiList)
		List<String> missingInUI = Instructors.validateInstructorList(apiInstructorNames);

		// STEP 4 — Result
		if (missingInUI.isEmpty()) {
			System.out.println("✅ All instructors are displayed correctly in UI.");
		} else {
			System.err.println("❌ Missing instructors in UI: " + missingInUI);
			Assert.fail("Some instructors missing in UI");
		}
	}
}
