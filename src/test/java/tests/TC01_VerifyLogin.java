package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import config.Config;
import pages.HomePage;
import pages.LoginPage;

public class TC01_VerifyLogin extends BaseTest {
	
	
	
	@Test
	public void verifyLogin() {
		LoginPage lp = new LoginPage(driver);
		HomePage hp = new HomePage(driver);
		
		lp.login(Config.USERNAME, Config.PASSWORD);
		
		Assert.assertTrue(hp.getPageTitle().contains("Products"));
		
	}

}
