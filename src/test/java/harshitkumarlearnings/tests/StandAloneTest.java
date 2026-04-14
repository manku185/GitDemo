package harshitkumarlearnings.tests;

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

import harshitkumarlearnings.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		String productName = "ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://rahulshettyacademy.com/client");
		LandingPage landingPage = new LandingPage(driver);
		driver.manage().window().maximize();
		
		driver.findElement(By.id("userEmail")).sendKeys("harkumar@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Manku1234!");
		driver.findElement(By.id("login")).click();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod = products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);		
		
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
	    wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
	    driver.findElement(By.cssSelector("[routerLink*='cart']")).click();
	    
	    List <WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
	    
	   Boolean match = cartProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(productName));
	   Assert.assertTrue(match);
	   driver.findElement(By.cssSelector(".totalRow button")).click();
	   
	   Actions a = new Actions(driver);
	   
	   a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "ind").build().perform();

	   wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));

	   List<WebElement> options = driver.findElements(By.cssSelector(".ta-item"));

	   for (WebElement option : options) {
	       if (option.getText().equalsIgnoreCase("India")) {
	           option.click();
	           break;
	       }
	   }
	   
	   wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ta-results")));
	   //a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();
	   
	   //wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
	   
	   //WebElement country = wait.until(ExpectedConditions.elementToBeClickable(
		//        By.xpath("(//button[contains(@class,'ta-item')])[2]")));
		//country.click();
	   
		WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(
			    By.cssSelector(".action__submit")));
		
		Actions actions = new Actions(driver);
		actions.moveToElement(submit).click().perform();
			//submit.click();
	   //driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
	   //driver.findElement(By.cssSelector(".action__submit")).click();
			
			WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(
				    By.cssSelector(".hero-primary")));
			String confirmMessage = message.getText();
	   
	   //String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
	   Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	   driver.close();   

	
	}

}
