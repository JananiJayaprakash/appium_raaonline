package testsfiles;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import Api_Files.Plans_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.PlansPage;

public class PlansTest extends baseclassnew {

	@Test(priority = 3)
	public void verifyPlansUI() throws InterruptedException {
		PlansPage planpage = new PlansPage(driver);
		planpage.navigateToProfilePage();
		planpage.navigateToPlansPage();

		String apiResponse = Plans_Api.Get_PlansforUser();
		JSONObject responseJson = new JSONObject(apiResponse);
		JSONArray plans = responseJson.getJSONArray("data");

		System.out.println("🔹 Starting Plans Page UI Validation");

		// Limit to first 2 plans for faster testing
		int limit = Math.min(1, plans.length());

		for (int i = 0; i < limit; i++) {
			JSONObject plan = plans.getJSONObject(i);
			String planName = plan.getString("name");
			JSONObject planVersion = plan.getJSONArray("plan_versions").getJSONObject(0);

			String featureTitle = planVersion.getString("feature_title");
//			String duration = planVersion.getString("duration_label");
			
			String duration = planVersion.isNull("duration_label") 
			        ? "Lifetime" 
			        : planVersion.getString("duration_label");
			
			String offerPrice = planVersion.getString("offer_price");

			System.out.println("\n🔸 Checking Plan: " + planName);

			boolean isDisplayed = planpage.isPlanDisplayed(planName);

			if (!isDisplayed) {
				System.out.println("Plan not visible. Scrolling...");
				planpage.scrollAndClick(planName);
				isDisplayed = planpage.isPlanDisplayed(planName);
			}
			Assert.assertTrue(isDisplayed, "❌ Plan not found in UI: " + planName);
			System.out.println("✅ Verified Plan in UI: " + planName);
			System.out.println("   ➤ Feature: " + featureTitle);
			System.out.println("   ➤ Duration: " + duration);
			System.out.println("   ➤ Offer Price: ₹ " + offerPrice);

			System.out.println("Plan: " + planName + ", Offer Price: " + offerPrice);
			planpage.clickPayButtonByPrice(offerPrice);

//			Thread.sleep(10000);
//			System.out.println("Manually proceed the payment process");
//			planpage.NavigateToMycoursePage();
		}

	}
}
