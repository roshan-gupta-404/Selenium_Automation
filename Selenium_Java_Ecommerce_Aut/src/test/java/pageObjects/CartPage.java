package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
	
//	Constructor
	public CartPage(WebDriver driver) {
		super(driver);
	}
	
//  Locators
	@FindBy(xpath = "//*[@id=\"output-cart\"]/table/tbody/tr")
	List<WebElement> productList;
	
	@FindBy(xpath = "//a[contains(text(),'Checkout')]")
	WebElement checkoutBtn;
	
	@FindBy(xpath = "//h1[normalize-space()='Checkout']")
	WebElement checkoutPageHeading;
	
//	//*[@id="output-cart"]/table/tbody/tr[1]/td[3]/form/div/input[1]

	
//	Actions
	public String getProductTitle(WebElement product) {
		return product.findElement(By.xpath("./td[2]/a")).getText();
	}
	public String getProductQuantitiy(WebElement product) {
		return product.findElement(By.xpath("./td[3]/form/div/input[1]")).getAttribute("value");
	}
	
	public void checkout() {
		checkoutBtn.click();
	}
	

	
}
