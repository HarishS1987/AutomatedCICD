package HarishAutomation;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import HarishAutomation.TestComponents.BaseTest;
import HarishAutomation.TestComponents.Retry;
import HarishAutomation.pageObject.CartPage;
import HarishAutomation.pageObject.CheckoutPage;
import HarishAutomation.pageObject.ConfirmationPage;
import HarishAutomation.pageObject.LandingPage;
import HarishAutomation.pageObject.ProductCatalouge;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ErrorValidationsTest extends BaseTest {

	@Test(groups= {"ErrorHandling"}, retryAnalyzer=Retry.class)
	//Negative scenario providing wrong credentials 
	public void LoginErrorValidation() throws IOException, InterruptedException {

		landingPage.loginApplication("harish.sukant88@gmail.com", "Harish0001"); // UserId="harish.sukant88@gmail.com" ,
																					// Password="Harish1987"
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());

	}

	@Test(groups= {"ErrorHandling"})
	//Negative scenario providing wrong product name
	public void ProductErrorValidation() throws InterruptedException, IOException {

		String productName = "ZARA COAT 3";
		String Country = "India";
		ProductCatalouge productCatalouge = landingPage.loginApplication("harish.sukant88@gmail.com", "Harish1987");
		List<WebElement> products = productCatalouge.getProductList();
		productCatalouge.addProductToCart(productName);
		
		CartPage cartPage = productCatalouge.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay("ZARA COAT 333");
		Assert.assertFalse(match);
		
	}

}
