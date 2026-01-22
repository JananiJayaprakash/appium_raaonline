package UtilsClasses;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {
    private static final String FILE_PATH = "config.properties";

    public static void saveCategoryId(int categoryId) {
        try (FileOutputStream fos = new FileOutputStream(FILE_PATH)) {
            Properties props = new Properties();
            props.setProperty("categoryId", String.valueOf(categoryId));
            props.store(fos, null);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static int loadCategoryId() {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(FILE_PATH)) {
            props.load(fis);
            return Integer.parseInt(props.getProperty("categoryId", "1")); // default 1
        } catch (IOException e) {
            return 1; // fallback
        }
    }
}

