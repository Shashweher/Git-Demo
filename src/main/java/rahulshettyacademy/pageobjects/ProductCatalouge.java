package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import rahulshettyacademy.abstractcomponents.AbstractComponent;

public class ProductCatalouge extends AbstractComponent{
WebDriver driver;
public ProductCatalouge(WebDriver driver) {
	super(driver);
	this.driver=driver;
	PageFactory.initElements( driver,this);
}
	
//List<WebElement> products =driver.findElements(By.cssSelector(".mb-3"));
@FindBy(css=".mb-3")
List<WebElement> products;
By productsby=By.cssSelector(".mb-3");
By addtocart =By.cssSelector(".card-body button:last-of-type");
By toastcont=By.cssSelector("#toast-container");
@FindBy(css=".ng-animating")
WebElement spinner;
public List<WebElement> getProductList() {
	waitforelementtoappear(productsby);
	return products;
}
public WebElement getproductByName(String productname) {
	WebElement prod = getProductList().stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3")).findFirst().orElse(null);
	return prod;
}
public void addproducttocart(String productname) throws InterruptedException {
	WebElement prod=getproductByName( productname);
  prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
  waitforelementtoappear(toastcont);
  waitforelementtodisappear(spinner);
	
	
	
}
}
