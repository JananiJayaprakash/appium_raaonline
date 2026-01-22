package testsfiles;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.annotations.Test;

import Api_Files.SubCategory_Api;
import BaseApi.Login_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.SubCategoryPage;

public class SubcategoryTest extends baseclassnew {

	@Test(priority = 3)
	public void Subcategory() {

		System.out.println("🔹 Getting Subcategory via API");

		// 1️⃣ Get all subcategories via API
		String apiResponse = SubCategory_Api.Get_subcategoryforUser(Login_Api.categoryId);
		System.out.println("API Response: " + apiResponse);

		JSONObject responseJson = new JSONObject(apiResponse);
		JSONArray subCategories = responseJson.optJSONArray("data");

		if (subCategories == null || subCategories.length() == 0) {
			System.err.println("❌ No subcategories returned from API!");
			return;
		}

		SubCategoryPage subCategoryPage = new SubCategoryPage(driver);
		System.out.println("🔹 Navigating to Videos Page");
		subCategoryPage.NavigateToVideosPage();

		// 2️⃣ Pick the first subcategory dynamically (or you can loop through all)
		JSONObject firstSubCategory = subCategories.getJSONObject(0);
		String subCategoryName = firstSubCategory.getString("name");
		System.out.println("🔹 Selecting SubCategory → " + subCategoryName);

		// 4️⃣ Scroll and click subcategory dynamically
		subCategoryPage.scrollAndClick(subCategoryName);

		System.out.println("✅ Test Completed Successfully");
	}
}
