package harshitkumarlearnings.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import harshitkumarlearnings.TestComponents.BaseTest;
import harshitkumarlearnings.pageobjects.CartPage;
import harshitkumarlearnings.pageobjects.CheckoutPage;
import harshitkumarlearnings.pageobjects.ConfirmationPage;
import harshitkumarlearnings.pageobjects.LandingPage;
import harshitkumarlearnings.pageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ErrorValidationsTest extends BaseTest {

	@Test(groups = {"ErrorHandling"},retryAnalyzer=harshitkumarlearnings.TestComponents.Retry.class)
	public void LoginErrorValidation() throws IOException
	{
        
		String productName = "ZARA COAT 3";
		
		ProductCatalogue productCatalogue = landingPage.loginApplication("harikumar@gmail.com", "Manku1234!");
		landingPage.getErrorMessage();
		Assert.assertEquals("Incorrect email password.", landingPage.getErrorMessage());
		
	}
	
	@Test
	public void ProductErrorValidation() throws IOException
	{
        
		String productName = "ZARA COAT 3";
		
		ProductCatalogue productCatalogue = landingPage.loginApplication("harkumar@gmail.com", "Manku1234!");
		
		List <WebElement>products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();
		
		Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
		
	}

}
