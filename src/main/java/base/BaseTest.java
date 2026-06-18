package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import config.Config;
import config.DriverFactory;

public class BaseTest {
	public static WebDriver driver;
	
	
	@BeforeMethod(alwaysRun = true)
	public void setUp() {
		Config.initFolders();
		DriverFactory.initDriver();
		driver = DriverFactory.getDriver();
		driver.get(Config.BASE_URL);
	}
	
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		DriverFactory.quitDriver();
	}

}
