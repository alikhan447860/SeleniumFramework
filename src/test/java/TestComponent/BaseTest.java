package TestComponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.io.InputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import AlikhanSDET.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	public WebDriver driver;
	public LandingPage lp;

	public WebDriver initializeDriver() throws IOException {

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\test\\java\\TestComponent\\GlobalData.properties");
		prop.load(fis);
		String browsername = System.getProperty("browser") != null ? System.getProperty("browser") : prop.getProperty("browser");
	//	String browsername = prop.getProperty("browser");

		if (browsername.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			// create a single ChromeDriver instance and assign it to the classes field
			driver = new ChromeDriver();
			// print capabilities by casting to ChromeDriver so we can access getCapabilities()
			System.out.println(((ChromeDriver) driver).getCapabilities());
		} else if (browsername.equalsIgnoreCase("firefox")) {
          WebDriverManager.firefoxdriver().setup();
          driver=new FirefoxDriver();
 
		} else if (browsername.equalsIgnoreCase("edge")) {
			// code for edge
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		return driver;
	}
	
	public  String  getscreenshot(String testCaseName, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File file= new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
		File source = ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
	}

	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws IOException {
		driver = initializeDriver();

		// initialize and store LandingPage in class field so tests can use lp without calling launchApplication()
		this.lp = new LandingPage(driver);
		this.lp.goTo();
		return this.lp;
	}
	
	public List<HashMap<String, String>> getJsonDataToMap(String FilePath ) throws IOException {
		// Try to read the file from the given path. Be tolerant about common
		// working-directory differences and fall back to classpath.
		String jsonContent = null;
		File file = new File(FilePath);
		System.out.println("Attempting to read JSON from: " + file.getAbsolutePath());
		if (file.exists()) {
			jsonContent = FileUtils.readFileToString(file, StandardCharsets.UTF_8);
		} else {
			// Try to recover from duplicated project-folder in path
			String userdir = System.getProperty("user.dir");
			String projectFolder = "seleniumFramewrokDesign";
			String duplicatedPrefix = userdir + File.separator + projectFolder;
			if (FilePath.startsWith(duplicatedPrefix)) {
				String alt = FilePath.replaceFirst(java.util.regex.Pattern.quote(duplicatedPrefix), userdir);
				File altFile = new File(alt);
				System.out.println("Trying alternate path: " + altFile.getAbsolutePath());
				if (altFile.exists()) {
					jsonContent = FileUtils.readFileToString(altFile, StandardCharsets.UTF_8);
				}
			}
		}

		if (jsonContent == null) {
			// Fallback to classpath resource: src/test/resources/AlikhanSDET/Data/PurchaseOrder.json
			InputStream is = getClass().getClassLoader().getResourceAsStream("AlikhanSDET/Data/PurchaseOrder.json");
			if (is != null) {
				byte[] bytes = is.readAllBytes();
				jsonContent = new String(bytes, StandardCharsets.UTF_8);
				System.out.println("Loaded PurchaseOrder.json from classpath resource");
			} else {
				throw new FileNotFoundException("Could not find JSON file at '" + FilePath + "' or on the classpath");
			}
		}

		// String to HashMap - use Jackson Databind hello ji
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
				});
		return data;
	}
	
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
