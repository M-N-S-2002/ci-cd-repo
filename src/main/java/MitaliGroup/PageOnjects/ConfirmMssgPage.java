package MitaliGroup.PageOnjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import MitaliGroup.AbstractMethods.AbstractMethod;

public class ConfirmMssgPage extends AbstractMethod {

    WebDriver driver;

    public ConfirmMssgPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    By confirmMessage = By.cssSelector(".hero-primary");

    public String getConfirmationMessage() {
        return driver.findElement(confirmMessage).getText();
    }
}