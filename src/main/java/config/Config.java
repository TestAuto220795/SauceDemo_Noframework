package config;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Config {
	
	private Config() {}
	
	//Folders
	public static final String REPORTS_FOLDER = "target/reports/";
	public static final String SCREENSHOTS_FOLDER = "target/screenshots/";
	
	//Application
	public static final String BASE_URL = "https://www.saucedemo.com/";
	public static final int EXPLICIT_WAIT = 10;
	public static final String BROWSER = System.getProperty("browser", "chrome");
	
	public static final String TIMESTAMP = LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss"));
	
	//Hardcoded credentials
	public static final String USERNAME = "standard_user";
	public static final String PASSWORD = "secret_sauce";
	
	//Create Folders if Doesn't exist
	public static void initFolders() {
		new File(REPORTS_FOLDER).mkdirs();
		new File(SCREENSHOTS_FOLDER).mkdirs();
	}
	
	

}
