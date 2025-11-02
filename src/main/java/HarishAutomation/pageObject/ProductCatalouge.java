//PageObject 
package HarishAutomation.pageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import HarishAutomation.AbstractComponents.AbstractComponent;

public class ProductCatalouge extends AbstractComponent{

	WebDriver driver;
	public ProductCatalouge(WebDriver driver) {
		
		super(driver);         // Every child class must serve the parent though parent class getting driver information from LandingPage but here from present class as well we have to serve parent class with super(driver); to remove error which will appear without this syntax.
		this.driver = driver;	
		PageFactory.initElements(driver,this);
	}

	//Elements
	@FindBy(className="mb-3")
	List<WebElement> products;
	
	@FindBy(css=".ng-animating")
	WebElement spinner;                  //spinner = animated element
	
	
	
	
	
	By productsBy = By.className("mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");
	
	//Actions
	
	public List<WebElement> getProductList() {
		
		waitForElementToAppear(productsBy);                       //before returning products verifying that it is reflecting on the page
		return products;
	}
	
	public WebElement getProductByName(String productName) {
		
		WebElement prod = getProductList().stream().
		          filter(P->P.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		
		return prod;
	}

	public void addProductToCart(String productName){
		
		WebElement prod = getProductByName(productName);
		prod.findElement(addToCart).click();
		waitForElementToAppear(toastMessage);
		waitForElementToDisappear(spinner);
	}
	
	
}

//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));   ->here this webelement is starting with By. not driver. thats why we can't write PageFactory element locator in this class