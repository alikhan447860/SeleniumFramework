package AlikhanSDET;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AlikhanSDET.AbstractComponents.Reusable;

public class LandingPage extends Reusable {

	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//input[@id='userEmail']")
	WebElement userEmail;
	
	@FindBy(xpath="//input[@id='userPassword']")
	WebElement userPassword;
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement submit;
	
	// avoid using a fragile full class value that may change; use a contains selector
	By errorBy = By.xpath("//div[contains(@class,'toast-message')]");
	
	public void loginapplication(String email, String password) {
		userEmail.sendKeys(email);
		userPassword.sendKeys(password);
		submit.click();
	}
	
	public String getErrorMessage() {
		waitforelementToAppear(errorBy);
		String errormessage = driver.findElement(errorBy).getText();
		System.out.println(errormessage);
		return errormessage;
	}
	
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}

}
