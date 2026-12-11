package MitaliGroup.PageOnjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CartPage {
	
	WebDriver driver;
	

	public  CartPage(WebDriver driver)
	{
		
	this.driver= driver;
	PageFactory.initElements(driver,this);
	}
	
	@FindBy(css=".cartSection h3")
	List<WebElement> MyProduct;
	
	@FindBy(css=".subtotal.cf button")
	WebElement ProdMatch;
	
//	List<WebElement> cartVal =  driver.findElements(By.cssSelector(".cartSection h3"));

	public Boolean getProductVal(String ProductName)
	{
		Boolean match = MyProduct.stream().anyMatch(productVal-> productVal.getText().equalsIgnoreCase(ProductName));
		return match;
		
	}

	public CheckOutPage ProductClick()
	{
		ProdMatch.click();
		
		CheckOutPage checkOut = new CheckOutPage(driver);
		return checkOut;
		
	}
	
}
