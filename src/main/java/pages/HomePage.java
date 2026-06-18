package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import base.BasePage;

public class HomePage extends BasePage{
	
	public HomePage(WebDriver driver) {
		super(driver);
		
		
	}
	
	@FindBy (xpath = "//span[contains(text(), 'Products')]")
	private WebElement pageTitle;
	
	@FindBy (xpath = "//select[@class = \"product_sort_container\"]")
	private WebElement sortbtn;
	
	@FindBy (xpath = "//div[@class = \"inventory_item\"]")
	private List<WebElement> products;
	
	@FindBy (xpath = "//div[@data-test = \"inventory-item-name\"]")
	private List<WebElement> productNames;
	
	
	
	public String getPageTitle() {
		return pageTitle.getText();
	}
	
	public List<String> getProductNames(){
		
		
		List<String> p = new ArrayList<>();
		
		for (WebElement name : productNames) {
			p.add(name.getText());
		}
		return p;
	}
	
	public void sortAZ() {
		Select s = new Select(sortbtn);
		s.selectByVisibleText("Name (A to Z)");
	}
	
	public void sortZA() {
		Select s = new Select(sortbtn);
		s.selectByVisibleText("Name (Z to A)");
		
	}

}
