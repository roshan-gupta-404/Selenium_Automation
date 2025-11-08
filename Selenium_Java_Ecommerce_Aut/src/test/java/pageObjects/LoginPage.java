package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
//	Constructor
	public LoginPage(WebDriver driver) {
		super(driver);
	}

//  Locators
	@FindBy(xpath = "//input[@id='input-email']")
	public WebElement inputEmail;

	@FindBy(xpath = "//input[@id='input-password']")
	public WebElement inputPassword;

	@FindBy(xpath = "//button[normalize-space()='Login']")
	public WebElement loginButton;
	
	@FindBy(xpath = "//a[normalize-space()='Continue']")
	public WebElement continueButton;
	
	@FindBy(xpath = "//div[@class='alert alert-danger alert-dismissible']")
	public WebElement errMsg;

//	Actions

	public void enterEmail(String email) {
		inputEmail.sendKeys(email);
	}

	public void enterPassword(String password) {
		inputPassword.sendKeys(password);
	}

	public void clickLogin() {
		loginButton.click();
	}
	
	public void newCustLogin() {
		continueButton.click();
	}
	

	public void scrollIntoView(WebElement element) {
      jsExecutor.executeScript("arguments[0].scrollIntoView(true);", element);
		
	}

	public void scrollBy() {
		jsExecutor.executeScript("window.scrollBy(0;, 500);");
	}
}
