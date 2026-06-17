package AlikhanSDET;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import AlikhanSDET.AbstractComponents.Reusable;

public class ConfirmationPage extends Reusable {
	WebDriver driver;

	@FindBy(xpath = "//h1[@class='hero-primary']")
	private WebElement confirmMessageElement;

	public ConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void confirmorder() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(confirmMessageElement));
		String confirmmessage = confirmMessageElement.getText();
		Assert.assertTrue(confirmmessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}

	// Return the confirmation message text so step definitions can assert against it
	public String getConfirmationMessage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(confirmMessageElement));
		return confirmMessageElement.getText();
	}
}
