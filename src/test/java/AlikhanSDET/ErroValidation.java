package AlikhanSDET;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import TestComponent.BaseTest;

public class ErroValidation extends BaseTest {

	@Test(groups = "ErrorHandling")
	public void loginErrorValidaton() throws InterruptedException, IOException {
		String productname = "ZARA COAT 3";

		// launchApplication is run by @BeforeMethod in BaseTest; use the initialized lp
		// field
		lp.loginapplication("khanali555@gmail.com", "ali222");
		String msg = lp.getErrorMessage();
		Assert.assertEquals(msg, "Incorrect email or password.");

		// div[@class='ng-tns-c4-14 toast-message ng-star-inserted']

	}

	@Test(retryAnalyzer = AlikhanSDET.AbstractComponents.Retry.class)
	public void ProductErrorvalidation() throws InterruptedException, IOException {
		String productname = "ZARA COAT 3";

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

		CartPage cartpage = new CartPage(driver);
		Boolean match = cartpage.checkproductincart("zara suit");

		Assert.assertTrue(match);
		

	}
}
