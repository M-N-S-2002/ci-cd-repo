package MitaliGroup.PageOnjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class OrderPage {
	
	WebDriver driver;
	

	public  OrderPage(WebDriver driver)
	{
		
	this.driver= driver;
	PageFactory.initElements(driver,this);
	}
	
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> MyProduct;
	

	
//	List<WebElement> cartVal =  driver.findElements(By.cssSelector(".cartSection h3"));

	public Boolean checkOrder(String ProductName)
	{
		Boolean match = MyProduct.stream().anyMatch(productVal-> productVal.getText().equalsIgnoreCase(ProductName));
		return match;
		
	}

	
	
}
