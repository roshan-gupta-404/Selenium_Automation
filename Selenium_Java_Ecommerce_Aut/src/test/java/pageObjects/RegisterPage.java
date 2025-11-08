package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {

//	Constructor
	public RegisterPage(WebDriver driver) {
		super(driver);
	}

//  Locators
	@FindBy(xpath = "//input[@id='input-firstname']")
	public WebElement mandatoryInputFirstName;

	@FindBy(xpath = "//input[@id='input-lastname']")
	public WebElement mandatoryInputLastName;

	@FindBy(xpath = "//input[@id='input-email']")
	public WebElement mandatoryInputEmail;

	@FindBy(xpath = "//input[@id='input-password']")
	public WebElement mandatoryInputPassword;

	@FindBy(xpath = "//input[@id='input-newsletter']")
	public WebElement newsLetterCheckbox;

	@FindBy(xpath = "//input[@name='agree']")
	public WebElement privacyPolicyCheckbox;

	@FindBy(xpath = "//button[normalize-space()='Continue']")
	public WebElement continueButton;
	
	@FindBy(xpath = "//div[@class='alert alert-danger alert-dismissible']")
	public WebElement errMsg;

//	Actions
	public void enterFirstName(String fName) {
		mandatoryInputFirstName.sendKeys(fName);
	}

	public void enterLastName(String lName) {
		mandatoryInputLastName.sendKeys(lName);
	}

	public void enterEmail(String email) {
		mandatoryInputEmail.sendKeys(email);
	}

	public void enterPassword(String password) {
		mandatoryInputPassword.sendKeys(password);
	}

	public void subscibeNewsletter() {
		newsLetterCheckbox.click();
	}

	public void agreePrivacyPolicy() {
		privacyPolicyCheckbox.click();
	}

	public void submitForm() {
		continueButton.click();
	}

	public void scrollIntoView(WebElement element) {
      jsExecutor.executeScript("arguments[0].scrollIntoView(true);", element);
		
	}

	public void scrollBy() {
		jsExecutor.executeScript("window.scrollBy(0;, 500);");
	}
}
