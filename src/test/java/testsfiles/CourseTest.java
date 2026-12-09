package testsfiles;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.annotations.Test;

import Api_Files.SubCategory_Api;
import BaseApi.Login_Api;
import Raaonline_2.RaaonlineProject.CoursePage;

public class CourseTest extends SubcategoryTest {

	@Test(priority = 4)
	public void courses() throws InterruptedException {

		// 1️⃣ Get all subcategories + courses via API
		String apiResponse = SubCategory_Api.Get_subcategoryforUser(Login_Api.categoryId);
		System.out.println("API Response: " + apiResponse);

		if (apiResponse == null || apiResponse.isEmpty()) {
			System.err.println("❌ No subcategories returned from API!");
			return;
		}

		// 2️⃣ Parse JSON Response
		JSONObject responseJson = new JSONObject(apiResponse);
		JSONArray subCategories = responseJson.optJSONArray("data");

		if (subCategories == null || subCategories.length() == 0) {
			System.err.println("❌ No subcategories found in 'data'!");
			return;
		}

		// 3️⃣ Start UI
		CoursePage coursePage = new CoursePage(driver);
		coursePage.NavigateToVideosPage();

		// 4️⃣ Loop through all subcategories
		int maxSubCategories = Math.min(3, subCategories.length());
		for (int i = 0; i < maxSubCategories; i++) {
			JSONObject subCategory = subCategories.getJSONObject(i);
			String subCatName = subCategory.getString("name");

			System.out.println("🔹 SubCategory → " + subCatName);

			// Scroll and click subcategory in UI
			coursePage.scrollAndClickSubCategoryByText(subCatName);
			Thread.sleep(2000);
			
			// 5️⃣ Loop through courses of this subcategory
			JSONArray courses = subCategory.optJSONArray("courses");
			if (courses != null && courses.length() > 0) {
				int maxCourses = Math.min(2, courses.length());
				for (int j = 0; j < maxCourses; j++) {
					JSONObject course = courses.getJSONObject(j);
					String courseName = course.getString("name");

					System.out.println("   🔸 Course → " + courseName);
					// Scroll and click course in UI
					coursePage.scrollAndClickCourseByText(courseName);

					Thread.sleep(1500);

					// Go back **only if this is not the last course**
					if (j != courses.length() - 1) {
						driver.navigate().back();
					}
				}
			}
		}
	}
}
