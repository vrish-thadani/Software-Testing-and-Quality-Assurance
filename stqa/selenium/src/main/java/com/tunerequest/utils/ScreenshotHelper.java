package com.tunerequest.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Captures PNG screenshots into stqa/screenshots/.
 */
public class ScreenshotHelper {

    public static String capture(WebDriver driver, String name) {
        if (driver == null) {
            return null;
        }
        File dir = new File("../screenshots");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
        String fileName = name.replaceAll("[^a-zA-Z0-9_-]", "_") + "_" + timestamp + ".png";
        File dest = new File(dir, fileName);

        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, dest);
            TestLogger.info("Saved screenshot: stqa/screenshots/" + fileName);
            return "../screenshots/" + fileName;
        } catch (IOException e) {
            TestLogger.error("Screenshot failed: " + e.getMessage());
            return null;
        }
    }
}
