package StepDefinition;

import java.io.IOException;

import org.testng.Assert;

import MitaliGroup.PageOnjects.CartPage;
import MitaliGroup.PageOnjects.CheckOutPage;
import MitaliGroup.PageOnjects.ConfirmMssgPage;
import MitaliGroup.PageOnjects.LandingPage;
import MitaliGroup.PageOnjects.ProductCatalog;
import MitaliGroup.TestComponenets.BaseTest;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepDefinitionImpl extends BaseTest {

    LandingPage langingpage;
    ProductCatalog productItems;
    CartPage myCartProduct;
    CheckOutPage checkOut;
    ConfirmMssgPage confirmation;

    @Given("I landed on Ecommerce Page")
    public void I_landed_on_ecommerce_page() throws IOException {

        langingpage = LaunchApplication();
    }

    @Given("^Logged with username (.+) and password (.+)$")
    public void Logged_with_username_and_password(String email, String password)
            throws InterruptedException {

        productItems = langingpage.loginApplication(email, password);
    }

    @When("^I add product (.+) to the cart$")
    public void i_add_product_to_the_cart(String productName) {

        productItems.ProdClick(productName);
    }

    @When("^Checkout (.+) and submit order$")
    public void checkout_and_submit_order(String productName)
            throws InterruptedException {

        myCartProduct = productItems.goToCart();

        Boolean match = myCartProduct.getProductVal(productName);

        Assert.assertTrue(match);

        checkOut = myCartProduct.ProductClick();

        checkOut.SelectCountry("India");

        confirmation = checkOut.submitOrder();
    }

    @Then("{string} message it displayed on ConfirmPage")
    public void message_is_displayed_on_confirm_page(String expectedMessage) {

        String confirmMsg = confirmation.getConfirmationMessage();

        Assert.assertTrue(
            confirmMsg.equalsIgnoreCase(expectedMessage)
        );
        driver.close();
    }
    
    
    @Then("{string} message it displayed")
    public void something_message_is_displayed(String errorMessage) {

        String errorMsg = landingpage.wrongCred();

        Assert.assertEquals(errorMessage,errorMsg);
        		driver.close();
    }
}