package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountCreatedPage extends BasePage {
	
//	Constructor
	public AccountCreatedPage(WebDriver driver) {
		super(driver);
	}
	
//  Locators
	@FindBy(css = "div[id='content'] h1")
	public WebElement successfulAccCreationMsg;
	
	@FindBy(xpath = "//a[normalize-space()='Continue']")
	public WebElement continueBtn;
	
	@FindBy(xpath = "//a[@class='dropdown-item'][normalize-space()='Login']")
	public WebElement loginLink;
	
	@FindBy(xpath = "//span[normalize-space()='My Account']")
	WebElement myAccountDropdown;
	
	@FindBy(xpath = "//a[@class='dropdown-item'][normalize-space()='Logout']")
	WebElement logoutLink;
	
	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement successMsg;
	
//	Actions
	public String getSucessMsg() {
		try {
			return successfulAccCreationMsg.getText();
		} catch (Exception e) {
			return e.getMessage();
		}
		
	}
	
	public void clickMyAccount() {
		myAccountDropdown.click();
	}
	
	public void clickLogout() {
		logoutLink.click();
	}
	
	public void clickContinue() {
		continueBtn.click();
	}
	
}
