package rahulshettyacademy;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.Retry;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.Checkoutpage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.ProductCatalouge;

public class ErrorValidation extends BaseTest {
@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
public void LoginErrorValidation() throws IOException, InterruptedException{
	
	
	String productName="ZARA COAT 3";
    
	landingpage.loginApplication("shashwatrastogi35@gmail.com","Shashwat123" );  
	//we have to write productcatl here as we moving from landing

	Assert.assertEquals("Incorrect email  password.", landingpage.getErrorMessage());
	






}
@Test 
public void ProductErrorValidation() throws IOException, InterruptedException{
	
	
	String productName="ZARA COAT 3";
    
	ProductCatalouge productcatalouge=landingpage.loginApplication("shashwatrastogi35@gmail.com","Shashwat123" );   //we have to write productcatl here as we moving from landing
	
	List<WebElement> products=productcatalouge.getProductList();
	        productcatalouge.addproducttocart(productName);
	        CartPage cartpage= productcatalouge.gotocartpage();          //we can access this method with productcatl because child can access property of their parent classes.
       
       Boolean match= cartpage.VerifyProductDisplay("ZARA COAT 33");
       Assert.assertFalse(match);
       


}
}