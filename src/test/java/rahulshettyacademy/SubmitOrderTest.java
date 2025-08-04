package rahulshettyacademy;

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

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.Checkoutpage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.Orderpage;
import rahulshettyacademy.pageobjects.ProductCatalouge;

public class SubmitOrderTest<TakeScreenshot> extends BaseTest {
	String productName="ZARA COAT 3";
@Test(dataProvider="getData",groups= {"Purchase"})
public void submitorder(HashMap<String,String> input) throws IOException, InterruptedException{
	
	
	
    
	ProductCatalouge productcatalouge=landingpage.loginApplication(input.get("email"),input.get("password"));   //we have to write productcatl here as we moving from landing
	
	List<WebElement> products=productcatalouge.getProductList();
	        productcatalouge.addproducttocart(input.get("product"));
	        CartPage cartpage= productcatalouge.gotocartpage();          //we can access this method with productcatl because child can access property of their parent classes.
       
       Boolean match= cartpage.VerifyProductDisplay(input.get("product"));
       Assert.assertTrue(match);
          Checkoutpage checkoutPage   =cartpage.gotoCheckout();
             checkoutPage.selectCountry("india");
           ConfirmationPage confirmationPage =   checkoutPage.submitOrder();
      

   String confirmMessage=confirmationPage.verifyConfirmationMessage();


Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));


}
@Test(dependsOnMethods= {"submitorder"})
public void orderHistoryTest() {
	ProductCatalouge productcatalouge=landingpage.loginApplication("shashwatrastogi35@gmail.com","Shashwat123" );
	Orderpage op=productcatalouge.gotoorderspage();
	Assert.assertTrue(op.VerifyOrderDisplay(productName));
}





@DataProvider
public Object[][] getData() throws IOException{
//HashMap<String,String> map=new HashMap<String,String>();
//	map.put("email","shashwatrastogi35@gmail.com");
//	map.put("password","Shashwat123");
//	map.put("product", "ZARA COAT 3");
//	
//	HashMap<String,String> map1=new HashMap<String,String>();
//	map1.put("email","shetty@gmail.com");
//	map1.put("password","Iamking@000");
//	map1.put("product", "ADIDAS ORIGINAL");
	 List<HashMap<String,String>> data=getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");
	return new Object[][] {{data.get(0)},{data.get(1)}};
	}







}