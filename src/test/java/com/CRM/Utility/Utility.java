package com.CRM.Utility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class Utility {

    public static void getScreenshot(WebDriver driver) {

        try {
            // Screenshot directory
            String dirPath = System.getProperty("user.dir") + File.separator + "Screenshots";
            File screenshotDir = new File(dirPath);

            // Create directory if not exists
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            TakesScreenshot ts = (TakesScreenshot) driver;
            File temp = ts.getScreenshotAs(OutputType.FILE);

            File dest = new File(
                    dirPath + File.separator + "Test" + System.currentTimeMillis() + ".png");

            FileHandler.copy(temp, dest);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
