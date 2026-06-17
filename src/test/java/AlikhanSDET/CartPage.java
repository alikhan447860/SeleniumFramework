package AlikhanSDET;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import AlikhanSDET.AbstractComponents.Reusable;

public class CartPage extends Reusable {
	WebDriver driver;

	@FindBy(xpath = "//div[@class='cartSection']/h3")
	private List<WebElement> listCartProducts;

	@FindBy(xpath = "//button[normalize-space()='Checkout']")
	private WebElement checkoutButton;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public Boolean checkproductincart(String productname) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfAllElements(listCartProducts));
		Boolean match = listCartProducts.stream()
				.anyMatch(cartprod -> cartprod.getText().equalsIgnoreCase(productname));
		Assert.assertTrue(match);
		return match;
	}



	public void gotoCheckout() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000)");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
		checkoutButton.click();
	}

}
