package MitaliGroup.PageOnjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import MitaliGroup.AbstractMethods.AbstractMethod;

public class LandingPage extends AbstractMethod{


		WebDriver driver;
		
		public LandingPage(WebDriver driver)
		{
			// constructor used for initialization
			super(driver);
			this.driver= driver;
			PageFactory.initElements(driver,this);
			
		}

		@FindBy(id="userEmail")
		WebElement userEmail;
		
		@FindBy(id="userPassword")
		WebElement passwordEl;
		
		@FindBy(id="login")
		WebElement submit;
		
//		ng-tns-c4-14 toast-message ng-star-inserted
		
		@FindBy(css=".toast-message")
		WebElement errorCredential;
		
//		public ProductCatalog loginApplication(String mail, String password)
//		{
//			userEmail.sendKeys(mail);
//			passwordEl.sendKeys(password);
////			waitForElementToBeclickable(submit);
//			submit.click();
////			submit.click();
//			ProductCatalog productItems = new ProductCatalog(driver);
//			return productItems;
//		}
//	
		public ProductCatalog loginApplication(String mail, String password) throws InterruptedException
		{
		    userEmail.sendKeys(mail);
		    passwordEl.sendKeys(password);

		    System.out.println("Login displayed : " + submit.isDisplayed());
		    System.out.println("Login enabled   : " + submit.isEnabled());

		    Thread.sleep(3000);   // only for debugging

		    submit.click();

		    return new ProductCatalog(driver);
		}
		public void goTo()
		{
			driver.get("https://rahulshettyacademy.com/client");
		}
		
		public String wrongCred()
		{
			waitForWebElementToAppear(errorCredential);
			return errorCredential.getText();
			
		}
}

