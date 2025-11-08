package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
//	Constructor
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
//  Locators
	@FindBy(xpath = "//span[normalize-space()='My Account']")
	WebElement myAccountDropdown;
	
	@FindBy(xpath = "//a[@class='dropdown-item'][normalize-space()='Register']")
	WebElement registerLink;
	
	@FindBy(xpath = "//a[@class='dropdown-item'][normalize-space()='Login']")
	WebElement loginLink;
	
	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement searchField;
	
	@FindBy(xpath = "//i[@class='fa-solid fa-magnifying-glass']")
	WebElement searchBtn;
	
//	Actions
	public void clickMyAccount() {
		myAccountDropdown.click();
	}
	public void clickRegister() {
		registerLink.click();
	}
	public void clickLogin() {
		loginLink.click();
	}
	public void enterSearchKey(String key) {
		System.out.println("from search");
		searchField.sendKeys(key);
	}
	public void clickSearch() {
		searchBtn.click();
	}
	
}
