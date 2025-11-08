package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchResultPage extends BasePage {
	
//	Constructor
	public SearchResultPage(WebDriver driver) {
		super(driver);
	}
	
//  Locators
	@FindBy(xpath = "//*[@class='content']/div/h4/a")
	List<WebElement> searchResults;
	
	@FindBy(xpath = "//div[@id='content']//h1")
	WebElement searchHeading;
	
//	Actions
	public List<WebElement> getSearchResult() {
		return searchResults;
	}
	public ExpectedCondition<WebElement> searchHeadingIsPresent() {
		return ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='content']//h1"));
	}
	public String  getSearchHeading() {
		return searchHeading.getText();
	}
}
