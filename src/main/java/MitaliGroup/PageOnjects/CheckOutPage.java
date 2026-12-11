package MitaliGroup.PageOnjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import MitaliGroup.AbstractMethods.AbstractMethod;

public class CheckOutPage extends AbstractMethod{
	
    WebDriver driver;
	
	public CheckOutPage(WebDriver driver) {
		super(driver);

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement selectountry;
	
	@FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")
	WebElement countryOption;
	
	@FindBy(css=".action__submit")
	WebElement submit;
	
	
	By countrySuggestions = By.cssSelector(".ta-results");
//	By submit = By.cssSelector(".action__submit");
	
	
	public void SelectCountry(String CountrySelected) throws InterruptedException
	{
		Actions a = new Actions(driver);

		a.sendKeys(selectountry, CountrySelected).perform();

		// Wait for country suggestions
		waitForElementToAppear(countrySuggestions);
		// Select India
		countryOption.click();
		
		
	}
	
	  public ConfirmMssgPage  submitOrder() {
		 

	        ((org.openqa.selenium.JavascriptExecutor) driver)
	                .executeScript("arguments[0].scrollIntoView({block:'center'});", submit);

	        ((org.openqa.selenium.JavascriptExecutor) driver)
	                .executeScript("arguments[0].click();", submit);
	        
	        return new ConfirmMssgPage(driver);
//	        return confrimMssg;
	        
	        

	        
	    }
	
	
	

	


	
}
