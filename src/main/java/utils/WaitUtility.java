package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import config.Config;

public class WaitUtility {
	
	private WebDriverWait wait;
	
	public WaitUtility(WebDriver driver) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(Config.EXPLICIT_WAIT));
		
	}
	
	public void waitForvisibility(WebElement ele) {
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	
	public void waitForClickable(WebElement ele) {
		wait.until(ExpectedConditions.elementToBeClickable(ele));
	}

}
