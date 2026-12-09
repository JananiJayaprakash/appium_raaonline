
package testsfiles;

import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Api_Files.EbookCategory_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.EbookCategoryPage;
import UtilsClasses.ConfigManager;

@Test(priority = 3)

public class EbookCategoryTest extends baseclassnew {

	public void verifyAllCategoriesAndEbooks() throws Exception {

		// 1️⃣ Navigate to Ebook Page
		EbookCategoryPage ebookPage = new EbookCategoryPage(driver);
		ebookPage.NavigateToEbookspage();
		Thread.sleep(2000);

		// 2️⃣ API CALL
		int categoryId = ConfigManager.loadCategoryId(); // load from file
		String apiResponse = EbookCategory_Api.Get_EbookcategoryforUser(categoryId);

//		String apiResponse = EbookCategory_Api.Get_EbookcategoryforUser(Login_Api.categoryId);

		JSONObject json = new JSONObject(apiResponse);
		JSONArray dataArray = json.getJSONArray("data");

		// Check if empty
		Assert.assertTrue(dataArray.length() > 0, "❌ API returned NO categories!");

		// 4️⃣ Verify Category Title in UI
		for (int i = 0; i < dataArray.length(); i++) {

			JSONObject categoryObj = dataArray.getJSONObject(i);
			String apiCategoryName = categoryObj.getString("name").trim();

			System.out.println("📘 Checking Category: " + apiCategoryName);

			// ✔ Scroll & verify category
			WebElement categoryElement = ebookPage.getEbbokElementByName(apiCategoryName);
			Assert.assertNotNull(categoryElement, "❌ Category not found in UI: " + apiCategoryName);

			Assert.assertEquals(categoryElement.getText().trim(), apiCategoryName, "❌ Category title mismatch!");

			JSONArray ebookList = categoryObj.getJSONArray("EbookCategoryInfos");
			if (ebookList.length() == 0) {
				System.out.println("   ⚠ No ebooks found → Skipping category: " + apiCategoryName);
				continue; // Jump to next category
			}

			for (int j = 0; j < ebookList.length(); j++) {

				JSONObject ebookObj = ebookList.getJSONObject(j);
				String apiEbookName = ebookObj.getString("name").trim();

				System.out.println("   → Checking Ebook: " + apiEbookName);

				// ✔ Scroll to ebook
				WebElement uiElement = ebookPage.getEbbokElementByName(apiEbookName);
				Assert.assertNotNull(uiElement, "❌ Ebook NOT found in UI: " + apiEbookName);

				String uiText = uiElement.getText().trim();
				System.out.println("UI name → " + uiText);

				Assert.assertEquals(uiText, apiEbookName, "❌ Ebook mismatch!");

			}
		}

		System.out.println("\n🎉 ALL Categories & ALL Ebooks Verified Successfully!");
	}
}
