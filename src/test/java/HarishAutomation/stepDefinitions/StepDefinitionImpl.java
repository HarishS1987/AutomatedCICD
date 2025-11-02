package HarishAutomation.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import HarishAutomation.TestComponents.BaseTest;
import HarishAutomation.pageObject.CartPage;
import HarishAutomation.pageObject.CheckoutPage;
import HarishAutomation.pageObject.ConfirmationPage;
import HarishAutomation.pageObject.LandingPage;
import HarishAutomation.pageObject.ProductCatalouge;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImpl extends BaseTest {

	public LandingPage landingPage;
	public ProductCatalouge productCatalouge;
	public ConfirmationPage confirmationPage;
	String Country = "india";

	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException {

		landingPage = launchApplication();

	}

	@Given("^Logged in with username (.+) and password (.+)$")
	public void Logged_in_with_username_and_password(String username, String password) {
		productCatalouge = landingPage.loginApplication(username, password);
	}

	@When("^I add product (.+) to Cart$")
	public void i_add_product_to_cart(String productName) {
		List<WebElement> products = productCatalouge.getProductList();
		productCatalouge.addProductToCart(productName);
	}

	@When("^Checkout (.+) and submit the order$")
	public void checkout_submit_order(String productName) {

		CartPage cartPage = productCatalouge.goToCartPage();

		Boolean match = cartPage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();

		checkoutPage.selectCountry(Country);
		confirmationPage =checkoutPage.submitOrder();
	}
	
	@Then("{string} message is displayed on ConfirmationPage")
	public void  message_displayed_ConfirmationPage(String string){
		
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
		driver.close();
	} 
	
	@Then("{string} message is displayed")
	public void error_message_displayed(String error){
		
		Assert.assertEquals(error, landingPage.getErrorMessage());
		driver.close();
		
	}
	
	

}
