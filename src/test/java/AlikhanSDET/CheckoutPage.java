package AlikhanSDET;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import AlikhanSDET.AbstractComponents.Reusable;
import java.time.Duration;
import java.util.List;

public class CheckoutPage extends Reusable {
	// keep a local reference (but ensure the superclass also receives the driver)
	WebDriver driver;

	@FindBy(xpath = "//input[@placeholder='Select Country']")
	private WebElement countryInput;

	@FindBy(xpath = "//button[contains(@class,'ta-item')]")
	private List<WebElement> countrySuggestions;

	@FindBy(xpath = "//a[contains(@class, 'btnn action__submit ')]")
	private WebElement submitButton;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		// initialize @FindBy annotated fields
		PageFactory.initElements(driver, this);
	}
	
	public void selectcountry(String countryname) {
		// wait for input and type the country
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(countryInput));
		countryInput.clear();
		countryInput.sendKeys(countryname);

		// wait for suggestions to appear, then select the matching option
		wait.until(ExpectedConditions.visibilityOfAllElements(countrySuggestions));

		for (WebElement option : countrySuggestions) {
			String text = option.getText().trim();
			if (text.equalsIgnoreCase(countryname) || text.toLowerCase().contains(countryname.toLowerCase())) {
				option.click();
				return;
			}
		}

		// fallback: try clicking the second item (previous behavior) if present
		if (countrySuggestions.size() >= 2) {
			countrySuggestions.get(1).click();
			return;
		}

		throw new RuntimeException("Country option not found for: " + countryname);
	}

	public void submitorder() {
		submitButton.click();
	}
}
