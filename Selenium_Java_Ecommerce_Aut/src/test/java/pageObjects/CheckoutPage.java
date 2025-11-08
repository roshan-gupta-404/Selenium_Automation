package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage extends BasePage {
	
//	Constructor
	public CheckoutPage(WebDriver driver) {
		super(driver);
	}
	
//  Locators
	@FindBy(xpath = "//h1[normalize-space()='Checkout']")
	WebElement checkoutHeading;
	
	@FindBy(xpath = "//input[@id='input-shipping-existing']")
	WebElement existingShippingAddress;
	
	@FindBy(xpath = "//input[@id='input-shipping-new']")
	WebElement newShippingAddress;
	
	@FindBy(xpath = "//select[@id='input-shipping-address']")
	WebElement existingAddressList;
	
	@FindBy(xpath = "//input[@id='input-shipping-firstname']")
	WebElement fName;
	
	@FindBy(xpath = "//input[@id='input-shipping-lastname']")
	WebElement lName;
	
	@FindBy(xpath = "//input[@id='input-shipping-company']")
	WebElement compName;
	
	@FindBy(xpath = "//input[@id='input-shipping-address-1']")
	WebElement address1;
	
	@FindBy(xpath = "//input[@id='input-shipping-address-2']")
	WebElement address2;
	
	@FindBy(xpath = "//input[@id='input-shipping-city']")
	WebElement city;
	
	@FindBy(xpath = "//input[@id='input-shipping-postcode']")
	WebElement postCode;
	
	@FindBy(xpath = "//select[@id='input-shipping-country']")
	WebElement countryDropDown;
	
	@FindBy(xpath = "//select[@id='input-shipping-zone']")
	WebElement stateDropDown;
	
	@FindBy(xpath = "//button[@id='button-shipping-address']")
	WebElement continueBtn;
	
	@FindBy(xpath = "//a[contains(text(),'Checkout')]")
	WebElement checkoutBtn;
	
	@FindBy(xpath = "//div[contains(text(),'Success: You have changed shipping address!')]")
	WebElement addressSaveSuccessMsg;
	
//	@FindBy(xpath = "//button[@class='btn-close']")
//	WebElement addMsgDismiss;
	
	@FindBy(xpath = "//button[@id='button-shipping-methods']")
	WebElement choseShipMethodBtn;
	
	@FindBy(xpath = "//button[@id='button-shipping-method']")
	WebElement selectShipMethodBtn;
	
	@FindBy(xpath = "//button[@id='button-payment-methods']")
	WebElement chosePaymentMethodBtn;
	
	@FindBy(xpath = "//button[@id='button-payment-method']")
	WebElement selectPaymentMethodBtn;
	
	@FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")
	WebElement methodSuccessMsg;
	
	@FindBy(xpath = "//button[@data-bs-dismiss='alert']")
	WebElement dismissSuccessMsg;
	
	@FindBy(xpath = "//textarea[@id='input-comment']")
	WebElement commentTextarea;
	
	@FindBy(xpath = "//button[@id='button-confirm']")
	public WebElement confirmOrderBtn;
	
	@FindBy(xpath = "//*[@id='shipping-new']")
	public WebElement shippingAddressForm;

	
//	//*[@id="output-cart"]/table/tbody/tr[1]/td[3]/form/div/input[1]

	
//	Actions
	public ExpectedCondition<WebElement> checkoutPageHeadingIsPresent() {
		return ExpectedConditions.presenceOfElementLocated(By.xpath("//h1[normalize-space()='Checkout']"));
	}
	
    public String getCheckoutHeading() {
        return checkoutHeading.getText();
    }
    
    public void clickNewShippingAddress() {
    	newShippingAddress.click();
    }
    
    public void clickExistingShippingAddress() {
    	existingShippingAddress.click();
    }

    public void selectExistingAddress(byte index) {
        Select select = new Select(existingAddressList);
        select.selectByIndex(index);
    }
    
    public void enterFirstName(String firstName) {
        fName.clear();
        fName.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        lName.clear();
        lName.sendKeys(lastName);
    }

    public void enterCompanyName(String company) {
        compName.clear();
        compName.sendKeys(company);
    }

    public void enterAddressLine1(String addr1) {
        address1.clear();
        address1.sendKeys(addr1);
    }

    public void enterAddressLine2(String addr2) {
        address2.clear();
        address2.sendKeys(addr2);
    }

    public void enterCity(String cityName) {
        city.clear();
        city.sendKeys(cityName);
    }

    public void enterPostCode(String code) {
        postCode.clear();
        postCode.sendKeys(code);
    }

    public void selectCountry(String countryName) {
        Select select = new Select(countryDropDown);
        select.selectByVisibleText(countryName);
    }

    public void selectState(String stateName) {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	stateDropDown = wait.until(ExpectedConditions.elementToBeClickable(stateDropDown));
        Select select = new Select(stateDropDown);
        select.selectByVisibleText(stateName);
    }
    public void clickContinueBtn() {
    	continueBtn.click();
    }

    public String getAddressSaveSuccessMsg() {
        return addressSaveSuccessMsg.getText();
    }

    public void clickChooseShippingMethod() {
        choseShipMethodBtn.click();
    }

    public void clickSelectShippingMethod() {
        selectShipMethodBtn.click();
    }

    public void selectDefaultShippingMethod() {
    	choseShipMethodBtn.click();
    	selectShipMethodBtn.click();
    }
    
    public void clickChoosePaymentMethod() {
        chosePaymentMethodBtn.click();
    } 
    
    public void clickSelectPaymentMethod() {
        selectPaymentMethodBtn.click();
    }
    
    public void selectDefaultPaymentMethod() {
    	chosePaymentMethodBtn.click();
    	selectPaymentMethodBtn.click();
    }
    
    public String getMethodSuccessMsg() {
        return methodSuccessMsg.getText();
    }
    
    public void dismissSuccessMsg() {
    	dismissSuccessMsg.click();;
    }

    public void enterComment(String comment) {
        commentTextarea.clear();
        commentTextarea.sendKeys(comment);
    }

    public void clickConfirmOrder() {
        confirmOrderBtn.click();
    }
    

    public void clickCheckoutButton() {
        checkoutBtn.click();
    }
    
	public void checkout() {
		checkoutBtn.click();
	}
	
	

	
}
