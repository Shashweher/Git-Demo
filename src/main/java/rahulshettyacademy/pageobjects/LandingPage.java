package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.abstractcomponents.AbstractComponent;

public class LandingPage extends AbstractComponent {
WebDriver driver;
public LandingPage(WebDriver driver) {
	super(driver);
	this.driver=driver;
	PageFactory.initElements( driver,this);
}
	
	
//driver.findElement(By.id("userEmail")).sendKeys("shashwatrastogi35@gmail.com");
	//pagefactory
@FindBy(id="userEmail") 
WebElement userEmail;

@FindBy(id="userPassword")
WebElement userpassword;

@FindBy(id="login")
WebElement submit;
@FindBy(css="[class*='flyInOut']")
WebElement errorMessage;


public ProductCatalouge loginApplication(String email,String password) {
	   userEmail.sendKeys(email);
	   userpassword.sendKeys(password);
	   submit.click();
	   ProductCatalouge productcatalouge=new ProductCatalouge(driver);     //we know that after click we move to productcatalouge page so we make object here
	   return productcatalouge;     //we have return object too.
}
public String getErrorMessage() {
	waitforWebElementelementtoappear(errorMessage);
	return errorMessage.getText();
}
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	
}
