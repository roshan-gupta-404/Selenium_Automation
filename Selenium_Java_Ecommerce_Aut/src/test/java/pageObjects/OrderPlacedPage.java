package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OrderPlacedPage extends BasePage {
	
//	Constructor
	public OrderPlacedPage(WebDriver driver) {
		super(driver);
	}
	
//  Locators
	@FindBy(xpath = "//h1[normalize-space()='Your order has been placed!']")
	WebElement orderPlacedSuccessMsg;
	
	@FindBy(xpath = "//a[normalize-space()='Continue']")
	WebElement continueBtn;
	
//	Actions
	public boolean isOrderPlacedMessageDisplayed() {
	    return orderPlacedSuccessMsg.isDisplayed();
	}

	public String getOrderPlacedMessageText() {
	    return orderPlacedSuccessMsg.getText();
	}

	public void clickContinueButton() {
	    continueBtn.click();
	}
	

	
}
