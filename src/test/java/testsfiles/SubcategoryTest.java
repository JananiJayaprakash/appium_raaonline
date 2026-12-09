package testsfiles;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import Api_Files.SubCategory_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.SubCategoryPage;
import UtilsClasses.ConfigManager;

public class SubcategoryTest extends baseclassnew {

	@Test(priority = 3)
	public void Subcategory() throws Exception {

		SubCategoryPage subCategoryPage = new SubCategoryPage(driver);

		// 🔹 Navigate to Videos page
		subCategoryPage.navigateToVideosPage();
		Thread.sleep(2000); // Wait for initial load

		// 🔹 Get subcategories via API
		System.out.println("🔹 Getting Subcategory via API");
		int categoryId = ConfigManager.loadCategoryId();
		String apiResponse = SubCategory_Api.Get_subcategoryforUser(categoryId);

		System.out.println("API Response: " + apiResponse);

		JSONObject responseJson = new JSONObject(apiResponse);
		JSONArray subCategories = responseJson.optJSONArray("data");

		if (subCategories == null || subCategories.length() == 0) {
			Assert.fail("❌ No subcategories returned from API!");
		}

		// 🔹 Track failures
		List<String> failedCourses = new ArrayList<>();

		// 🔹 Loop through ALL subcategories
		for (int s = 0; s < subCategories.length(); s++) {

			JSONObject subCategory = subCategories.getJSONObject(s);
			String subCategoryHeader = subCategory.getString("abbreviation");

			System.out.println("\n" + "=".repeat(60));
			System.out.println(
					"🔹 TESTING SUBCATEGORY [" + (s + 1) + "/" + subCategories.length() + "] → " + subCategoryHeader);
			System.out.println("=".repeat(60));

			// 🔹 Scroll + Click subcategory
			subCategoryPage.scrollAndClickSubCategory(subCategoryHeader);

			// ⏳ Extra wait for courses to load
			Thread.sleep(2000);

			// 🔹 Verify courses
			JSONArray courses = subCategory.getJSONArray("courses");

			if (courses.length() == 0) {
				System.out.println("⚠ No courses in this subcategory - skipping");
				continue;
			}

			List<String> apiCourseNames = new ArrayList<>();

			for (int i = 0; i < courses.length(); i++) {
				JSONObject course = courses.getJSONObject(i);
				String courseName = course.getString("name");
				apiCourseNames.add(courseName);

				System.out.println("\n🔍 [" + (i + 1) + "/" + courses.length() + "] Verifying course → " + courseName);

				boolean isDisplayed = subCategoryPage.scrollToCourse(courseName);

				if (!isDisplayed) {
					String error = subCategoryHeader + " > " + courseName;
					failedCourses.add(error);
					System.out.println("⚠ WARNING: Course NOT found - " + courseName);
				} else {
					System.out.println("✅ Course displayed: " + courseName);
				}

				Thread.sleep(500); // Small delay between verifications
			}
		}

//		 🔹 Final report
		System.out.println("\n" + "=".repeat(10));
		if (failedCourses.isEmpty()) {
			System.out.println("🎉 ALL SUBCATEGORIES AND COURSES VERIFIED SUCCESSFULLY!");
		} else {
			System.out.println("⚠ COMPLETED WITH " + failedCourses.size() + " FAILURES:");
			for (String failed : failedCourses) {
				System.out.println("  ❌ " + failed);
			}
		}
		System.out.println("=".repeat(10));
		// ✅ Fail test if there were any failures
		if (!failedCourses.isEmpty()) {
			Assert.fail("❌ " + failedCourses.size() + " courses were not found on UI");
		}
	}
}
