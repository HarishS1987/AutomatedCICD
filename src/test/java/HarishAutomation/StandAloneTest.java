package HarishAutomation;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import HarishAutomation.TestComponents.BaseTest;
import HarishAutomation.pageObject.CartPage;
import HarishAutomation.pageObject.CheckoutPage;
import HarishAutomation.pageObject.ConfirmationPage;
import HarishAutomation.pageObject.OrderPage;
import HarishAutomation.pageObject.ProductCatalouge;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.WebElement;

public class StandAloneTest extends BaseTest{
	
	String productName="ZARA COAT 3"; 
	
	@Test(dataProvider="getData",groups={"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws InterruptedException, IOException {
		
		
		String Country = "india"; 
		ProductCatalouge productCatalouge = landingPage.loginApplication(input.get("email"), input.get("password"));   //UserId="harish.sukant88@gmail.com" , Password="Harish1987"
		
		List<WebElement> products = productCatalouge.getProductList();
		productCatalouge.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalouge.goToCartPage();
		
		Boolean match = cartPage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		
		checkoutPage.selectCountry(Country);
	
		ConfirmationPage confirmationPage =checkoutPage.submitOrder();
		
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
			
	}
	
	@Test(dependsOnMethods= {"submitOrder"})
	public void OrderHistoryTest(){
		
		ProductCatalouge productCatalouge = landingPage.loginApplication("harish.sukant88@gmail.com","Harish1987"); 
		OrderPage orderPage = productCatalouge.goToOrderPage();
		Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
	}
	
	
	@DataProvider
	public Object[][] getData() throws IOException{
//		
//		HashMap<String,String> map = new HashMap<>();
//		
//		map.put("email","harish.sukant88@gmail.com");
//		map.put("password", "Harish1987");
//		map.put("product", "ZARA COAT 3");
//		
//		HashMap<String,String> map1 = new HashMap<>();
//		map1.put("email","shiva.sukant8@gmail.com");
//		map1.put("password", "Shiva1987");
//		map1.put("product", "IPHONE 13 PRO");
		
		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\HarishAutomation\\data\\PurchaseOrder.json");
		
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
	
	
	
	
	
	
	
	
}
