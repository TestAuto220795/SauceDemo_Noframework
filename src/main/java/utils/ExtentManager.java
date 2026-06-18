package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import config.Config;

public class ExtentManager {
	
	public static ExtentReports extent;
	
	public static ExtentReports getInstance() {
		
		
		
		if(extent == null) {
			ExtentSparkReporter sparkreporter = new ExtentSparkReporter(Config.REPORTS_FOLDER+ "_" + Config.TIMESTAMP+"report.html");
			extent = new ExtentReports();
			sparkreporter.config().setDocumentTitle("Automation Report for Sauce Demo Website");
			extent.attachReporter(sparkreporter);
			extent.setSystemInfo("Environment", "Prod");
			extent.setSystemInfo("Date", Config.TIMESTAMP);
		}
		
		return extent;
		
	}

}
