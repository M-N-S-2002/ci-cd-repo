package MitaliGroup.AbstractMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import MitaliGroup.PageOnjects.CartPage;
import MitaliGroup.PageOnjects.OrderPage;

public class AbstractMethod {

	WebDriver driver;
	public AbstractMethod(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(css="[routerlink*='cart']")
	WebElement Cart;
	
	@FindBy(css="[routerlink*='myorders']")
	WebElement orders;
	
	public void waitForElementToAppear(By findBy)
	{
		
	
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(findBy));
	
	}
	
	public void waitForWebElementToAppear(WebElement ell)
	{
		
	
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.visibilityOf(ell));
	
	}
	

	
	public void waitForElementToDissapear(By ell)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(ell));
	}
	
	public void waitForElementToBeclickable(WebElement submit)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(submit));
	}
	
	

	
	public CartPage goToCart()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    wait.until(ExpectedConditions.elementToBeClickable(Cart));
		Cart.click();
		CartPage MyCartProduct = new CartPage(driver);
		return MyCartProduct;
	}
	
	public OrderPage goToOrder()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    wait.until(ExpectedConditions.elementToBeClickable(orders));
		orders.click();
		OrderPage MyOrderPage = new OrderPage(driver);
		return MyOrderPage;
	}
	
	
}
