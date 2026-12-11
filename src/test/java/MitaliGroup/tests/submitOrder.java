package MitaliGroup.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import MitaliGroup.PageOnjects.CartPage;
import MitaliGroup.PageOnjects.CheckOutPage;
import MitaliGroup.PageOnjects.ConfirmMssgPage;
import MitaliGroup.PageOnjects.LandingPage;
import MitaliGroup.PageOnjects.OrderPage;
import MitaliGroup.PageOnjects.ProductCatalog;
import MitaliGroup.TestComponenets.BaseTest;

public class submitOrder extends BaseTest {
	String ProdName = "ZARA COAT 3";
	
	
	@Test(dataProvider="getdata",groups= {"Purchase"})
	public void SubmitOrder(HashMap<String,String> input) throws InterruptedException, IOException {
		// TODO Auto-generated method stub

		ProductCatalog productItems = landingpage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement> items = productItems.getProductList();
		productItems.ProdClick(input.get("productname"));
		CartPage MyCartProduct = productItems.goToCart();
		Boolean match = MyCartProduct.getProductVal(input.get("productname"));

		Assert.assertTrue(match);
		CheckOutPage checkOut = MyCartProduct.ProductClick();
		checkOut.SelectCountry("India");
		ConfirmMssgPage confirmation = checkOut.submitOrder();
		String confirmMsg = confirmation.getConfirmationMessage();
		Assert.assertTrue(confirmMsg.equalsIgnoreCase("Thankyou for the order."));
 
	}
	
	@Test(dependsOnMethods= {"SubmitOrder"})
	public void CheckOrder() throws InterruptedException
	{
		ProductCatalog productItems = landingpage.loginApplication("mitali@gmail.com", "Mitali@2002");
		OrderPage orderpage=productItems.goToOrder();
		Assert.assertTrue(orderpage.checkOrder(ProdName));	
		
	}

//	@DataProvider
//	public Object[][] getdata()
//	{
//		return new Object[][] {{"mitali@gmail.com","Mitali@2002","ZARA COAT 3"},{"mitaliaug2002@gmail.com","Mitali20","ADIDAS ORIGINAL"}};
//		
//	}
	
//	@DataProvider
//	public Object[][] getdata()
//	{
//		
//		HashMap<String,String> map = new HashMap<String,String>();
//		map.put("email", "mitali@gmail.com");
//		map.put("password", "Mitali@2002");
//		map.put("productname", "ZARA COAT 3");
//		
//		
//		HashMap<String,String> map1 = new HashMap<String,String>();
//		map1.put("email", "mitaliaug2002@gmail.com");
//		map1.put("password", "Mitali20");
//		map1.put("productname", "ADIDAS ORIGINAL");
//		return new Object[][] {{map},{map1}};
//		
//	}
	
	@DataProvider
	public Object[][] getdata() throws IOException
	{
		
		List<HashMap<String,String>> data=  getJsonDataToMap(System.getProperty("user.dir")
                + "\\src\\test\\java\\MitaliGroup\\data\\purchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
		
	}
	
	
}
