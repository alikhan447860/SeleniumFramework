package AlikhanSDET.stepDefination;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import AlikhanSDET.CartPage;
import AlikhanSDET.CheckoutPage;
import AlikhanSDET.ConfirmationPage;
import AlikhanSDET.LandingPage;
import AlikhanSDET.ProductCatlalog;
import TestComponent.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepDefinationImpl extends BaseTest {
	public LandingPage landingpage;

	@Given("I am on the Ecommerce website")
	public void i_landed_on_ecommerce_page() throws IOException {
		landingpage = launchApplication();
	}

	@Given("Logged in with username {string} and password {string}")
	public void logged_in_with_username_and_password(String name, String password) {
		landingpage.loginapplication(name, password);

	}

	@When("I add product {string} to cart")
	public void i_add_product_to_cart(String productName) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		ProductCatlalog pc = new ProductCatlalog(driver);
		List<WebElement> products = pc.getproductslist();
		pc.addproducttocart(productName);
		js.executeScript("window.scrollTo(0, 0)");
		pc.gotoCartPage();
	}

	@When("checkout {string} and submit the order")
	public void checkout_and_submit_the_order(String productName) {
		CartPage cartpage = new CartPage(driver);
		Boolean match = cartpage.checkproductincart(productName);
		Assert.assertTrue(match);
		cartpage.gotoCheckout();
		CheckoutPage checkoutpage = new CheckoutPage(driver);
		checkoutpage.selectcountry("india");
		checkoutpage.submitorder();

	}

	@Then("I should see the confirmation message {string}")
	public void message_is_displayed_on_confirmationpage(String expectedMessage) {
		ConfirmationPage cp = new ConfirmationPage(driver);
		String actual = cp.getConfirmationMessage();
		Assert.assertTrue(actual.equalsIgnoreCase(expectedMessage));

	}
	@Then("{string} message should be displayed")
	public void error_message_should_be_displayed(String string) {
		String actualErrorMessage = landingpage.getErrorMessage();
		Assert.assertEquals(actualErrorMessage, string);
		driver.close();
	}
}
