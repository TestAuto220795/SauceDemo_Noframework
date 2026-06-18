package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;
import utils.WaitUtility;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	
	}
	
	@FindBy (xpath = "//input[contains(@id, 'user-name')]")
	private WebElement txtuser;
	
	@FindBy (xpath = "//input[contains(@id, 'password')]")
	private WebElement txtpwd;
	
	@FindBy (xpath = "//input[contains(@id, 'login-button')]")
	private WebElement btnlogin;
	
	public void login(String username, String password) {
		wait.waitForvisibility(txtuser);
		txtuser.sendKeys(username);
		wait.waitForvisibility(txtpwd);
		txtpwd.sendKeys(password);
		wait.waitForClickable(btnlogin);
		btnlogin.click();
	}

}
