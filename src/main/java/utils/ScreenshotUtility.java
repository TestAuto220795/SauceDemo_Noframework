package utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import config.Config;
import config.DriverFactory;

public class ScreenshotUtility {
	
	public static String captureScreenshot(String testName) {
		File src = ((TakesScreenshot)DriverFactory.getDriver()).getScreenshotAs(OutputType.FILE);
		
		String path = Config.SCREENSHOTS_FOLDER + testName + Config.TIMESTAMP + ".png";
		
		try {
			FileUtils.copyFile(src, new File(path));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return path;
	}

}
