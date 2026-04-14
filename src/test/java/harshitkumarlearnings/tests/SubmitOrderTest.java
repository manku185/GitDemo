package harshitkumarlearnings.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import harshitkumarlearnings.TestComponents.BaseTest;
import harshitkumarlearnings.pageobjects.CartPage;
import harshitkumarlearnings.pageobjects.CheckoutPage;
import harshitkumarlearnings.pageobjects.ConfirmationPage;
import harshitkumarlearnings.pageobjects.LandingPage;
import harshitkumarlearnings.pageobjects.OrderPage;
import harshitkumarlearnings.pageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest {
	
	String productName = "ZARA COAT 3";

	@Test(dataProvider="getData", groups= {"Purchase"})
	public void submitOrder(HashMap <String,String> input) throws IOException
	{
        
		
		
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		
		List <WebElement>products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCartPage();
		
		Boolean match = cartPage.VerifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
	   
	   String confirmMessage = confirmationPage.getConfirmationMessage();
	   Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	
	}
	
	@Test(dependsOnMethods = {"submitOrder"})
	public void OrderHistoryTest()
	{
		ProductCatalogue productCatalogue = landingPage.loginApplication("harkumar@gmail.com", "Manku1234!");
		OrderPage orderPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
	}
	
	public String gerScreenshot(String testCaseName) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
	}
	
	//Extent Reports - 
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
	
		
		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\harshitkumarlearning\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)} , {data.get(1) } };
	}
//	HashMap<String,String> map = new HashMap<String,String>();
	//	map.put("email", "harkumar@gmail.com");
	//	map.put("password", "Manku1234");
	//	map.put("product", "ZARA COAT 3");
		
	//	HashMap<String,String> map1 = new HashMap<String,String>();
	//	map1.put("email", "mankusingh@gmail.com");
	//	map1.put("password", "Manku1234@");
	//	map1.put("product", "ADIDAS ORIGINAL");
	

}
