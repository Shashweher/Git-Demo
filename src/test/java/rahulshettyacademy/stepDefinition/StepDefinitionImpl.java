package rahulshettyacademy.stepDefinition;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.Checkoutpage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalouge;

public class StepDefinitionImpl extends BaseTest {
public LandingPage landingPage;
public ProductCatalouge productCatalouge;
public ConfirmationPage confirmationPage;
@Given("I landed on Ecommerce Page")
public void I_landed_on_Ecommerce_Page() throws IOException {
	landingPage=launchApplication();
}
@Given("^Logged in with username (.+) and password(.+)$")
public void logged_in_username_and_password(String username,String password) {
	 productCatalouge=landingpage.loginApplication(username,password);
}
@When("^I add product (.+) to Cart$")
public void i_add_product_to_cart(String productName) throws InterruptedException
{
	List<WebElement> products =productCatalouge.getProductList();
	productCatalouge.addproducttocart(productName);
	
}
@When("^Checkout (.+) and submit the orders")
public void checkout_submit_order(String productName) {
	CartPage cartPage =productCatalouge.gotocartpage();
	  Boolean match= cartPage.VerifyProductDisplay(productName);
      Assert.assertTrue(match);
         Checkoutpage checkoutPage   =cartPage.gotoCheckout();
            checkoutPage.selectCountry("india");
    confirmationPage =   checkoutPage.submitOrder();
}
@Then("{string} message is displayed on ConfirmationPage")

}
