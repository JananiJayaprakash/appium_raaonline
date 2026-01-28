package BaseClass;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class baseclassnew {

	public static AppiumDriver driver;
	public static AppiumDriverLocalService service;

	@BeforeSuite
	public void configureAppium() throws MalformedURLException {
//		System.out.println("🔹 Performing API login before launching app...");
//
//		List<Map<String, String>> users = ConfigReader.getAllUsers();
//
//		for (Map<String, String> user : users) {
//
//			String username = user.get("username");
//			String password = user.get("password");
//			Login_Api.loginUser(username, password);
//		}

//        Login_Api.loginUser("6383317837", "123456");

		service = new AppiumServiceBuilder()
				.withAppiumJS(new File("C:\\nvm4w\\nodejs\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress("127.0.0.1").usingPort(4723).build();
		service.start();

		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("samsung Testing");

		// 🔥 CRITICAL SETTINGS
		options.setNoReset(true);
		options.setFullReset(false);

		// ❌ DO NOT set app path
		// options.setApp("Janbuild.apk");
		options.setDeviceName("samsung Testing");
		options.setApp("C:\\Users\\janan\\git\\appium\\src\\main\\java\\Resourses\\jan20.apk");

		driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
		System.out.println("✅ App launched (session preserved)");
	}

	@AfterSuite
	public void tearDown() {

		if (driver != null) {
			driver.quit();
		}

		if (service != null && service.isRunning()) {
			service.stop();
		}

		System.out.println("🛑 Appium session closed");
	}
}
