package MitaliGroup.PageOnjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import MitaliGroup.AbstractMethods.AbstractMethod;

public class ProductCatalog extends AbstractMethod{


		WebDriver driver;
		
		
		public ProductCatalog(WebDriver driver)
		{
			// constructor used for initialization
			super(driver);
			this.driver= driver;
			PageFactory.initElements(driver,this);
			
		}
		
		

		@FindBy(css=".mb-3")
		List<WebElement> items;
		
		
		
//		By spinner = By.cssSelector(".ng-animating");
		By spinner = By.cssSelector(".ngx-spinner-overlay");
		
		
		By ProductBy = By.cssSelector(".mb-3");
		By ProductN = By.cssSelector("b");
		By addToCart = By.cssSelector(".card-body button:last-of-type");
		
		By Toast = By.cssSelector("#toast-container");
		
		public List<WebElement> getProductList()
		{
			waitForElementToAppear(ProductBy);
			return items;
			
		}
		
		public WebElement getProductByName(String ProductName)
		{
			WebElement prod=  
					getProductList().stream().filter(products-> products.findElement(ProductN).getText().equals(ProductName)).findFirst().orElse(null);
			
			return prod;
		}
		
		
		
		public void ProdClick(String productName)
		{
			
			WebElement prod= getProductByName(productName);
			prod.findElement(addToCart).click();
			waitForElementToAppear(Toast);
			waitForElementToDissapear(spinner);
		}
	
}
