package testCases;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CartPage;
import pageObjects.CheckoutPage;
import pageObjects.HomePage;
import pageObjects.ProductPage;
import pageObjects.SearchResultPage;
import utils.ExcelDataProvider;

public class Test_Buy_Functionality extends BaseClass {

	@Test
	public void verifyBuyProductFunctionality() throws InterruptedException {
		logger.info("****** verifyBuyProductFunctionality ******");
		Test_Login_Functionality login = new Test_Login_Functionality();
		try {
			String email = properties.getProperty("loginEmail");
			String pass = properties.getProperty("loginPass");
			
			login.login(email, pass);
			Thread.sleep(2000);
			buyProductBySearch("iMac", (byte) 1, null);
		} catch (Exception e) {
			e.printStackTrace(); 
		}
		logger.info("****** verifyBuyProductFunctionality ******");
	}

	public void buyProductBySearch(String productName, byte unit, String newAddress) throws InterruptedException {
		HomePage hp = new HomePage(driver);
		SearchResultPage sr = new SearchResultPage(driver);
		ProductPage pp = new ProductPage(driver);
		CartPage cp = new CartPage(driver);
		CheckoutPage chp = new CheckoutPage(driver);
		String msg;

		navigateToHomePage();

		hp.enterSearchKey(productName);
		hp.clickSearch();

		waitFor5Sec.until(sr.searchHeadingIsPresent());

		List<WebElement> searchResult = sr.getSearchResult();

		for (WebElement webElement : searchResult) {
			if (webElement.getText().equalsIgnoreCase(productName)) {
				webElement.click();
				break;
			}
			
			// make sure to stop the loop as soon as driver navigate to another page
			// otherwise loop will continue and throw stale element error.
		}

		waitFor5Sec.until(pp.productTitleIsPresent());

		pp.enterQuantity(unit);
		pp.addToCart();
		msg = pp.getSuccessMsg();

		if (!msg.toLowerCase().contains("success")) {
			logger.error("Test Failed");
			logger.debug("Debug logs");
			Assert.fail("Add to cart failed");
		}

		Thread.sleep(1000);
		pp.closeAlert();
		pp.goToCart();

		cp.checkout();

		waitFor5Sec.until(chp.checkoutPageHeadingIsPresent());

		if (newAddress == null) {
			chp.clickExistingShippingAddress();
			chp.selectExistingAddress((byte) 1);
		} else {
			chp.clickNewShippingAddress();
			if (chp.shippingAddressForm.isDisplayed()) {
//			    fill shipping address form
				chp.enterFirstName("Aarav");
				chp.enterLastName("Verma");
				chp.enterCompanyName("TechNova Solutions");
				chp.enterAddressLine1("221B MG Road");
				chp.enterAddressLine2("Near Central Mall");
				chp.enterCity("Pune");
				chp.enterPostCode("411045");
				chp.selectCountry("India");
				chp.selectState("Maharashtra");
				chp.clickContinueBtn();
			}
		}		

		msg = chp.getAddressSaveSuccessMsg();
		if (!msg.toLowerCase().contains("success")) {
			logger.error("Test Failed");
			logger.debug("Debug logs");
			Assert.fail("Address save failed");
		}
		chp.dismissSuccessMsg();
		Thread.sleep(3000);

		chp.selectDefaultShippingMethod();
		msg = chp.getMethodSuccessMsg();
		if (!msg.toLowerCase().contains("success")) {
			logger.error("Test Failed");
			logger.debug("Debug logs");
			Assert.fail("Select shipping failed");
		}
		chp.dismissSuccessMsg();

		chp.selectDefaultPaymentMethod();
		if (!msg.toLowerCase().contains("success")) {
			logger.error("Test Failed");
			logger.debug("Debug logs");
			Assert.fail("Select payment method failed");
		}
		chp.dismissSuccessMsg();

		chp.enterComment("");
		actions.moveToElement(chp.confirmOrderBtn).perform();
		chp.clickConfirmOrder();

		try {
			wait.until(ExpectedConditions
						.presenceOfElementLocated(By.xpath("//h1[normalize-space()='Your order has been placed!']")));
			} catch (Exception e) {
				logger.error("Test Failed");
				logger.debug("Debug logs");
				Assert.fail();
			}

	}
}

////Data Driven BuyProduct
//@Test(dataProvider = "productList", dataProviderClass = ExcelDataProvider.class)
//public void verifyBuyProductFunctionality_DDT(String productName, String n, String address) throws InterruptedException {
//	logger.info("****** verifyBuyProductFunctionality ******");
//	Test_Login_Functionality login = new Test_Login_Functionality();
//	byte unit = 0;
//	try {
//		login.login("tseqsaat@mail.com", "123qwea!");
//		Thread.sleep(2000);
//		try {
//			unit = Byte.parseByte(n);
//		} catch (Exception e) {
//			Assert.fail("Invalid unit");
//		}
//		buyProductBySearch(productName, unit, address);
//	} catch (Exception e) {
//		e.printStackTrace(); 
//	}
//	logger.info("****** verifyBuyProductFunctionality ******");
//}
