package HarishAutomation.pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import HarishAutomation.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {

	WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(css="[placeholder='Select Country']")
	private WebElement country;
	
	@FindBy(xpath="//div[@class='details__user']/div/div/a")
	private WebElement submit;
	
	@FindBy(css=".ta-item:nth-child(3)")
	private WebElement selectedCountry;
	
	private By result = By.cssSelector(".ta-results");
	
	
	public void selectCountry(String countryName) {
		Actions a = new Actions(driver);
		a.sendKeys(country,countryName).build().perform();
	    waitForElementToAppear(By.cssSelector(".ta-results"));
		selectedCountry.click(); 
	}
	
	public ConfirmationPage submitOrder() {
	    waitForElementToBeClickable(submit);

	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", submit);

	    js.executeScript("arguments[0].click();", submit);           //Works even if overlay/pop-up or animation blocks the normal click , Bypasses Selenium native click restrictions
	    return new ConfirmationPage(driver);
	}

}
