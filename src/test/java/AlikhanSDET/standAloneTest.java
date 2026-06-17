package AlikhanSDET;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import AlikhanSDET.AbstractComponents.Reusable;
import AlikhanSDET.LandingPage;
import TestComponent.BaseTest;

public class standAloneTest extends BaseTest {

	@Test(dataProvider = "getData", groups = "Purchase")
	public void submitorder(HashMap<String, String> input) throws InterruptedException, IOException {
		// String productname = "ZARA COAT 3";

		lp.loginapplication(input.get("email"), input.get("password"));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollBy(0,2000)");
		Thread.sleep(2000);

		// Find and click Add to Cart for ZARA COAT 3
		ProductCatlalog pc = new ProductCatlalog(driver);
		List<WebElement> products = pc.getproductslist();
		// JSON uses the key "productName"; fall back to "product" if present for
		// backward compatibility with older data files.
		String productKey = input.getOrDefault("productName", input.get("product"));
		pc.addproducttocart(productKey);

		// Scroll to top and use JS click
		js.executeScript("window.scrollTo(0, 0)");

//		WebElement cartBtn = driver.findElement(By.xpath("(//button[@class='btn btn-custom'])[3]"));
		pc.gotoCartPage();

//		js.executeScript("arguments[0].click();", 
//				driver.findElement(By.xpath("(//button[@class='btn btn-custom'])[3]")));

		CartPage cartpage = new CartPage(driver);
		Boolean match = cartpage.checkproductincart(productKey);

//		List<WebElement> listcartproducts = driver.findElements(By.xpath("//div[@class='cartSection']/h3"));
//		Boolean match = listcartproducts.stream()
//				.anyMatch(cartprod -> cartprod.getText().equalsIgnoreCase(productname));
		Assert.assertTrue(match);
		cartpage.gotoCheckout();

		CheckoutPage checkoutpage = new CheckoutPage(driver);
		checkoutpage.selectcountry("india");
		checkoutpage.submitorder();

		// driver.findElement(By.xpath("(//button[@class='btn
		// btn-primary'])[3]")).click();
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

	// verify zara coat 3 is display in order section after placing order

	@Test(dependsOnMethods = { "submitorder" })
	public void orderHistoryTest() throws InterruptedException, IOException {
		String productname = "ZARA COAT 3";
		lp.loginapplication("khanali6068@gmail.com", "Ali@12345");
		lp.gotoOrderPage();
		OrderPage orderpage = new OrderPage(driver);
		orderpage.VerifyorderisDisplayed(productname);

	}
	
	
	@DataProvider
	public Object[][] getData() throws IOException {
//		HashMap<String, String> map = new HashMap<String, String>();
//		map.put("email", "khanali6068@gmail.com");
//		map.put("password", "Ali@12345");
//		map.put("product", "ADIDAS ORIGINAL");
//
//		HashMap<String, String> map1 = new HashMap<String, String>();
//		map1.put("email", "shetty@gmail.com");
//		map1.put("password", "Iamking@000");
//		map1.put("productName", "ZARA COAT 3");
		
		// Build path robustly so it works regardless of working directory
		String path = Paths.get(System.getProperty("user.dir"), "src", "test", "java", "AlikhanSDET", "Data", "PurchaseOrder.json").toString();
		System.out.println("Using JSON path: " + path);
		try {
			List<HashMap<String,String>> data= getJsonDataToMap(path);
			return new Object[][] { {data.get(0) }, { data.get(1) } };
		} catch (Exception e) {
			System.err.println("Failed to load test data from: " + path);
			e.printStackTrace();
			// Rethrow as runtime so TestNG reports a clear failure for the DataProvider
			throw new RuntimeException("Unable to load test data", e);
		}
	}
}
