package HarishAutomation.pageObject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import HarishAutomation.AbstractComponents.AbstractComponent;

public class OrderPage extends AbstractComponent{

	WebDriver driver;
	
	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(css=("tr td:nth-child(3)"))
	List<WebElement> productsNames;
	
	
	
	public Boolean VerifyOrderDisplay(String productName) {
		Boolean match = productsNames.stream().anyMatch(p->p.getText().equalsIgnoreCase(productName));
		return match;
		
	}
	

}
