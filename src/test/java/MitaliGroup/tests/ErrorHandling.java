package MitaliGroup.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import MitaliGroup.PageOnjects.CartPage;
import MitaliGroup.PageOnjects.ProductCatalog;
import MitaliGroup.TestComponenets.BaseTest;
import MitaliGroup.TestComponenets.Retry;
public class ErrorHandling extends BaseTest{

	@Test(groups= {"ErrorHandling"}, retryAnalyzer=Retry.class)
	public void LoginPageValidation() throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		
		String ProdName= "ZARA COAT 3";
		
		landingpage.loginApplication("mitali@gmail.com", "Mitaliii@2002");
		
//		Assert.assertEquals("Incorrect email or password.", landingpage.wrongCred());
		// intentionally failing
		Assert.assertEquals("Incorrect email password.", landingpage.wrongCred());
		System.out.println("How u doing??");
		
		
	}
		@Test
		public void productCartValidation() throws InterruptedException
		{
			String ProdName= "ZARA COAT 3";
			ProductCatalog productItems = landingpage.loginApplication("mitali@gmail.com", "Mitali@2002");
			List<WebElement> items = productItems.getProductList();
			productItems.ProdClick(ProdName);
			CartPage MyCartProduct = productItems.goToCart(); 
			Boolean match = MyCartProduct.getProductVal("ZARA COAT 33");
			Assert.assertFalse(match);		 	
	}
	
}
