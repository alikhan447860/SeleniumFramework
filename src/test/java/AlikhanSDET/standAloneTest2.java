package AlikhanSDET;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import AlikhanSDET.AbstractComponents.Reusable;

public class standAloneTest2 extends Reusable {

	public standAloneTest2(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) throws InterruptedException {
		String productname = "ZARA COAT 3";

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		LandingPage lp = new LandingPage(driver);
		lp.goTo();
		lp.loginapplication("khanali6068@gmail.com", "Ali@12345");

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollBy(0,2000)");
		Thread.sleep(2000);

		// Find and click Add to Cart for ZARA COAT 3
		ProductCatlalog pc = new ProductCatlalog(driver);
		List<WebElement> products = pc.getproductslist();
		pc.addproducttocart(productname);

		// Scroll to top and use JS click
		js.executeScript("window.scrollTo(0, 0)");
	
//		WebElement cartBtn = driver.findElement(By.xpath("(//button[@class='btn btn-custom'])[3]"));
      pc.gotoCartPage();	
   
//		js.executeScript("arguments[0].click();", 
//				driver.findElement(By.xpath("(//button[@class='btn btn-custom'])[3]")));
		
		
   CartPage cartpage = new CartPage(driver);
 Boolean match =  cartpage.checkproductincart(productname);
   
//		List<WebElement> listcartproducts = driver.findElements(By.xpath("//div[@class='cartSection']/h3"));
//		Boolean match = listcartproducts.stream()
//				.anyMatch(cartprod -> cartprod.getText().equalsIgnoreCase(productname));
	Assert.assertTrue(match);
	cartpage.gotoCheckout();
	
	CheckoutPage checkoutpage = new CheckoutPage(driver);
	checkoutpage.selectcountry("india");
	checkoutpage.submitorder();
		
	//	driver.findElement(By.xpath("(//button[@class='btn btn-primary'])[3]")).click();
//		Actions a = new Actions(driver);
//		a.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")), "india").build().perform();
//		// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(@class,'ta-item')][2]")));
//		a.moveToElement(driver.findElement(By.xpath("//button[contains(@class,'ta-item')][2]"))).click().build()
//				.perform();

//		driver.findElement(By.xpath("//a[contains(@class, 'btnn action__submit ')]")).click();
//		String ordersummary = driver.findElement(By.xpath("//h1[@class='hero-primary']")).getText();
//		Assert.assertTrue(ordersummary.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	ConfirmationPage cp = new ConfirmationPage(driver);
	cp.confirmorder();

	}

}
