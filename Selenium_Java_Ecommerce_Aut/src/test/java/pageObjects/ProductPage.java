package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage extends BasePage {
	
//	Constructor
	public ProductPage(WebDriver driver) {
		super(driver);
	}
	
//  Locators
	@FindBy(xpath = "//*[@id='content']/div[1]/div[2]/h1")
	WebElement productTitle;
	
	@FindBy(xpath = "//*[@id='content']/div[1]/div[2]/ul[1]/li[1]/a")
	WebElement productBrand;
	
	@FindBy(xpath = "//div[@id='content']//div//div//ul//li//h2//span")
	WebElement productPrice;
	
	@FindBy(xpath = "//input[@id='input-quantity']")
	WebElement inputQuantity;
	
	@FindBy(xpath = "//button[@id='button-cart']")
	WebElement addToCartBtn;
	
	@FindBy(xpath = "//div[@id='alert']//div")
	WebElement successMsg;
	
	@FindBy(xpath = "//button[@data-bs-dismiss='alert']")
	WebElement dismissAlert;
	
	@FindBy(xpath = "//button[@data-bs-toggle='dropdown']")
	WebElement cartBtn;
	
	@FindBy(xpath = "//*[@id='cart']/div/ul/li/div/p/a[1]")
	WebElement goToCartBtn;
	
//	Actions
	public String getProductTitle() {
		return productTitle.getText();
	}
	public String getBrandName() {
		return productBrand.getText();
	}
	public String getPrice() {
		return productPrice.getText();
	}
	public void enterQuantity(byte unit) {
		inputQuantity.clear();
		inputQuantity.sendKeys(Integer.toString(unit));
	}
	public void addToCart() {
		addToCartBtn.click();
	}
	public String getSuccessMsg() {
		return successMsg.getText();
	}
	public void clickOnCart() {
		cartBtn.click();
	}
	public void goToCart() {
		cartBtn.click();
		goToCartBtn.click();
	}
	public void closeAlert() {
		dismissAlert.click();
	}
	public ExpectedCondition<WebElement> productTitleIsPresent() {
		return ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id='content']/div[1]/div[2]/h1"));
	}
	
}
