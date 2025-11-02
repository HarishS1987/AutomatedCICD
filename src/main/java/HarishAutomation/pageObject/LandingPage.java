package HarishAutomation.pageObject;
//PageObject should not contain any data it only focus on Elements and Actions as below
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import HarishAutomation.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver){
		super(driver);                               //sending driver object to the AbstractComponent Parent class with the help of super keyword
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	//WebElement userEmailid = driver.findElement(By.id("userEmail"));
	
	//PageFactory
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement passwordElement;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	
	//Action methods
	
	public ProductCatalouge loginApplication(String userid, String password) {
		
		userEmail.sendKeys(userid);
		passwordElement.sendKeys(password);
		submit.click();
		ProductCatalouge productCatalouge = new ProductCatalouge(driver);       //creating next page object here only at the last step of Landing page and return object to the StandAloneTest testFile
		return productCatalouge;                                                //Encapsulation
	}
	
	public String getErrorMessage() {
		waitForElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	
	public void goTo(){
		
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	

}
