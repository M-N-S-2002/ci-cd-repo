package MitaliGroup.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import MitaliGroup.PageOnjects.CartPage;
import MitaliGroup.PageOnjects.CheckOutPage;
import MitaliGroup.PageOnjects.ConfirmMssgPage;
import MitaliGroup.PageOnjects.LandingPage;
import MitaliGroup.PageOnjects.ProductCatalog;


public class standAlone {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		String ProdName= "ZARA COAT 3";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		LandingPage obj = new LandingPage(driver);
		obj.goTo();
		ProductCatalog productItems = obj.loginApplication("mitali@gmail.com", "Mitali@2002");
		
		List<WebElement> items = productItems.getProductList();
		
		productItems.ProdClick(ProdName);
		CartPage MyCartProduct = productItems.goToCart(); 
		Boolean match = MyCartProduct.getProductVal(ProdName);

		Assert.assertTrue(match);
		CheckOutPage checkOut = MyCartProduct.ProductClick();
		
		 checkOut.SelectCountry("India");
		 ConfirmMssgPage confirmation = checkOut.submitOrder();

		 String confirmMsg = confirmation.getConfirmationMessage();

		 Assert.assertTrue(confirmMsg.equalsIgnoreCase("Thankyou for the order."));
		
		System.out.print("heyy success!!");
		
		driver.quit();

	}
	
}
