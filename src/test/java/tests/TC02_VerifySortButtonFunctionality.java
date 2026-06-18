package tests;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.BaseTest;
import config.Config;
import pages.HomePage;
import pages.LoginPage;

public class TC02_VerifySortButtonFunctionality extends BaseTest{
	
	

		
	
	@Test(priority = 1)
	public void testSortAZ() {
		LoginPage lp = new LoginPage(driver);
		lp.login(Config.USERNAME, Config.PASSWORD);
	
		HomePage hp = new HomePage(driver);
		hp.sortAZ();
		List<String> actualList = hp.getProductNames();
		System.out.println(actualList);
		List<String> expectedList = new ArrayList<>(actualList);
		System.out.println(expectedList);
		Collections.sort(expectedList);
		Assert.assertEquals(actualList, expectedList);
		
	}
	
	@Test(priority = 2)
	public void testSortZA() {
		LoginPage lp = new LoginPage(driver);
		lp.login(Config.USERNAME, Config.PASSWORD);
	
		HomePage hp = new HomePage(driver);
		hp.sortZA();
		List<String> actualList = hp.getProductNames();
	//	System.out.println(actualList);
		List<String> expectedList = new ArrayList<>(actualList);
		System.out.println(expectedList);
		Collections.sort(expectedList, Collections.reverseOrder());
		Assert.assertEquals(actualList, expectedList);
		
	}
	
}