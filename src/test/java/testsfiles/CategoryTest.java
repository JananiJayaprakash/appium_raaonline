package testsfiles;

import org.testng.Assert;
import org.testng.annotations.Test;

import Api_Files.Category_Api;
import BaseApi.Login_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.CategoryPage;

public class CategoryTest extends baseclassnew {
//public class CategoryTest extends LoginTest {

    @Test(priority = 2)
    public void categorySelectionTest() {

        System.out.println("🔹 Starting Category Hybrid Test");

        int categoryId = Login_Api.categoryId;
        System.out.println("🔹 Category ID from Login API: " + categoryId);

        Assert.assertTrue(categoryId > 0, "❌ Category ID is invalid");

        String categoryName = Category_Api.getCategoryForUser(categoryId);

        // Select in UI
        CategoryPage page = new CategoryPage(driver);
        page.selectCategory(categoryName);

        System.out.println("🎉 Category sync successful");
    }
}
