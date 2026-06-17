package AlikhanSDET;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AlikhanSDET.AbstractComponents.Reusable;

public class ProductCatlalog extends Reusable {

	WebDriver driver;

	public ProductCatlalog(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//div[contains(@class,'mb-3')]")
	List<WebElement> products;

	By productBy = By.xpath("//div[contains(@class,'mb-3')]");

	public List<WebElement> getproductslist() {
		waitforelementToAppear(productBy);
		return products;
	}

	public WebElement getproductbyname(String productname) {
		WebElement prod = getproductslist().stream()
				.filter(p -> p.findElement(By.xpath(".//b")).getText().equalsIgnoreCase(productname)).findFirst()
				.orElse(null);
		if (prod == null) {
			throw new RuntimeException("Product not found: " + productname);
		}
		return prod;
	}

	public void addproducttocart(String productname) {
		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement prod = getproductbyname(productname);
		js.executeScript("arguments[0].scrollIntoView(true);", prod);
		WebElement addBtn = prod.findElement(By.xpath(".//div[@class='card-body']//button[2]"));
		js.executeScript("arguments[0].click();", addBtn);
		waitforelementToAppear(By.xpath("//div[@id='toast-container']"));
		waitforelementToDisappear(By.cssSelector(".ng-animating"));
	}
	
}
