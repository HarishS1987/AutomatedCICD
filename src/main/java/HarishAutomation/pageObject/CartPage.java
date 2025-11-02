package HarishAutomation.pageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import HarishAutomation.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent{

	WebDriver driver;
	
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	//Elements
	@FindBy(css=".cart h3")
	List<WebElement> cartProducts;
	
	//driver.findElement(By.cssSelector("div[class*='ng-star-inserted'] button")).click();
	@FindBy(css="div[class*='ng-star-inserted'] button")
	WebElement checkoutEle;
	
	//Actions
	public Boolean verifyProductDisplay(String ProductName) {
		Boolean match = cartProducts.stream().anyMatch(P->P.getText().equalsIgnoreCase(ProductName));
		return match;
	}
	
	public CheckoutPage goToCheckout(){
		checkoutEle.click();
		return new CheckoutPage(driver);              //Encapsulation
	}
	
	
	
	

	 
}
