package testCases;

import java.io.IOException;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.asserts.SoftAssert;

import utils.ReadProperties;

public class BaseClass {
	public static WebDriver driver;
	public WebDriverWait wait;
	public WebDriverWait waitFor5Sec;
	public ChromeOptions chromeOptions;
	public EdgeOptions edgeOptions;
	public SoftAssert softAssert;
	public Logger logger;
	public String appUrl;
	public Actions actions;
	public ReadProperties properties;

	@BeforeClass(alwaysRun = true)
	@Parameters({ "browser" })
	public void setup(@Optional("") String browser) throws IOException {
		System.out.println("********Setup before class is called**************");
		
		logger = LogManager.getLogger(this.getClass());	
		System.out.println("Before class");
		switch (browser) {
		case "chrome":
			chromeOptions = new ChromeOptions();
			chromeOptions.setExperimentalOption("excludeSwitches", new String[] { "enable-automation" });
			chromeOptions.addArguments("--force-device-scale-factor=1"); // 80%
			chromeOptions.addArguments("--high-dpi-support=1");
//			Setting for Headless
//			options.addArguments("--headless=new");
//	     	options.addArguments("--window-size=1920,1080");
			break;

		case "edge":
			edgeOptions = new EdgeOptions();
			edgeOptions.setExperimentalOption("excludeSwitches", new String[] { "enable-automation" });
			edgeOptions.addArguments("--force-device-scale-factor=1"); // 80%
			edgeOptions.addArguments("--high-dpi-support=1");
//			Setting for Headless
//			options.addArguments("--headless=new");
//	      	options.addArguments("--window-size=1920,1080");
			break;

		default:
			chromeOptions = new ChromeOptions();
			chromeOptions.setExperimentalOption("excludeSwitches", new String[] { "enable-automation" });
			chromeOptions.addArguments("--force-device-scale-factor=1"); // 80%
			chromeOptions.addArguments("--high-dpi-support=1");
//			Setting for Headless
//			options.addArguments("--headless=new");
//	      	options.addArguments("--window-size=1920,1080");
		}

		switch (browser) {
		case "chrome":
			driver = new ChromeDriver(chromeOptions);
			break;
		case "edge":
			driver = new EdgeDriver(edgeOptions);
			break;
		default:
			System.out.println("Invalid/Unsupported browser or browser not provided -- Initializing Chrome Browser");
			driver = new ChromeDriver(chromeOptions);
			break;
		}

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		waitFor5Sec = new WebDriverWait(driver, Duration.ofSeconds(5));
		softAssert = new SoftAssert();
		properties = new ReadProperties("\\testdata\\input\\config.properties");

		driver.manage().deleteAllCookies();
		driver.manage().window().maximize(); // comment in headless, arguments of headless will handile the window size.
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//		Launching website
		appUrl = properties.getProperty("appUrl");
		driver.get(appUrl);
		
		actions = new Actions(driver);

//		jsExecutor = (JavascriptExecutor) driver;
	}

	public String getTitleOfPage() {
		return driver.getTitle();
	}
	public void navigateToHomePage() {
		driver.navigate().to(appUrl);
	}

	@AfterClass(alwaysRun = true)
	public void tearDown() throws InterruptedException {
//		Thread.sleep(3000);
		softAssert.assertAll();
		driver.quit();
	}
}
