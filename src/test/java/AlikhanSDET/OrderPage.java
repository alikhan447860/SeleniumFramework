package AlikhanSDET;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Wait;
import org.testng.Assert;

import AlikhanSDET.AbstractComponents.Reusable;

public class OrderPage extends Reusable {
	WebDriver driver;

	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//tr//td[2]")
	List<WebElement> listorderProducts;

	public void VerifyorderisDisplayed(String productname) throws InterruptedException {

		Thread.sleep(2000); // Consider using explicit waits instead of Thread.sleep for better reliability
		Boolean match = listorderProducts.stream()
				.anyMatch(cartprod -> cartprod.getText().equalsIgnoreCase(productname));
		Assert.assertTrue(match);
		System.out.println("Product is displayed in order history: " + productname);
	}

}
