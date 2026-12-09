package UtilsClasses;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import java.io.*;

public class ConfigManager {
    // Make sure to include the .properties extension
    private static final String FILE_PATH = "C:\\Users\\janan\\git\\appium\\configManager.properties";

    // Save category ID to properties file
    public static void saveCategoryId(int categoryId) {
        try {
            File file = new File(FILE_PATH);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs(); // create folder if missing
            }

            Properties props = new Properties();
            props.setProperty("categoryId", String.valueOf(categoryId));

            try (FileOutputStream fos = new FileOutputStream(file)) {
                props.store(fos, null);
                System.out.println("💾 Category ID saved to file: " + FILE_PATH);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load category ID from properties file
    public static int loadCategoryId() {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(FILE_PATH)) {
            props.load(fis);
            int id = Integer.parseInt(props.getProperty("categoryId", "1")); // default 1
            System.out.println("📂 Loaded Category ID from file: " + id);
            return id;
        } catch (IOException e) {
            System.out.println("⚠️ Config file not found, using default Category ID = 1");
            return 1; // fallback
        }
    }
}
