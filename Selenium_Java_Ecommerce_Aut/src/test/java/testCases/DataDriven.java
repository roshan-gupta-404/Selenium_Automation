package testCases;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountCreatedPage;
import pageObjects.HomePage;
import pageObjects.RegisterPage;
import utils.ExcelDataProvider;
import utils.Screenshot;

public class DataDriven extends BaseClass {
//	Data Driven Login
	@Test(dataProvider = "loginData", dataProviderClass = ExcelDataProvider.class)
	public void verifyLoginFunctionality_DDT(String email, String pass) {
		logger.info("****** Starting TC001_Login_Functionality_Test*******");
		Test_Login_Functionality login = new Test_Login_Functionality();
		try {			
			login.login(email, pass);
//    		 Verifying whether registration was successful or not.
			try {
				waitFor5Sec.until(ExpectedConditions.or(ExpectedConditions.titleIs("My Account"), ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@class='alert alert-danger alert-dismissible']"))));
			} catch (Exception pe) {
				try {
					waitFor5Sec.until(ExpectedConditions.or(ExpectedConditions.titleIs("My Account"),
							ExpectedConditions.visibilityOfElementLocated(
									By.xpath("//div[@class='alert alert-danger alert-dismissible']"))));
				} catch (Exception se) {
					System.out.println(se.getMessage());
				}
			}
			
			try {
//				Assert.assertEquals(getTitleOfPage(), "My Account", "Login Failed");
				if(getTitleOfPage().equals("My Account")) {
					Assert.assertTrue(true);
				}
				else {
					logger.error("Test Failed");
					logger.debug("Debug logs");
					Assert.fail();
				}
			} catch (Exception e) {
				System.out.println(e.getMessage());
				Assert.fail();
				
			}
			
		} catch (Exception e) {
			logger.error("Test Failed");
			logger.debug("Debug logs");
			Assert.fail();
		}
		logger.info("******Finished TC001_Login_Functionality_Test*******");
	}

	//	Data driven Registration
	@Test(dataProvider = "registerData", dataProviderClass = ExcelDataProvider.class)
	public void verifyAccountRegisteration_DDT(String fName, String lName, String email, String pass, String newsLetter,
			String privacyPolicy, String caseName, String expectedResult, String expectedStatus, String actualStatus)
			throws InterruptedException, IOException {

		// Initializing Page objects
		HomePage homepage = new HomePage(driver);
		RegisterPage registerpage = new RegisterPage(driver);
		AccountCreatedPage acp = new AccountCreatedPage(driver);

		System.out.println("Executing: " + caseName);

		navigateToHomePage();

		// Navigating to registration page
		homepage.clickMyAccount();
		homepage.clickRegister();

//		Filling form
		registerpage.enterFirstName(fName);
		registerpage.enterLastName(lName);
		registerpage.enterEmail(email);
		registerpage.enterPassword(pass);

//			Scrolling and filling hidden fields
		try {
			registerpage.scrollIntoView(registerpage.continueButton); // Scrolling down
			wait.until(ExpectedConditions.elementToBeClickable(registerpage.continueButton));

			if ("Y".equals(newsLetter.toUpperCase()) && !registerpage.newsLetterCheckbox.isSelected())
				registerpage.subscibeNewsletter();
			if ("Y".equals(privacyPolicy.toUpperCase()) && !registerpage.privacyPolicyCheckbox.isSelected())
				registerpage.agreePrivacyPolicy();

			registerpage.submitForm();

		} catch (Exception pe) {
			try {
				registerpage.scrollIntoView(registerpage.continueButton);
				wait.until(ExpectedConditions.elementToBeClickable(registerpage.continueButton));

				if ("Y".equals(newsLetter.toUpperCase()) && !registerpage.newsLetterCheckbox.isSelected())
					registerpage.subscibeNewsletter();
				if ("Y".equals(privacyPolicy.toUpperCase()) && !registerpage.privacyPolicyCheckbox.isSelected())
					registerpage.agreePrivacyPolicy();

				registerpage.submitForm();

			} catch (Exception se) {
				System.out.println(se.getMessage());
			}
		}

//		 Waiting for either new page loads or error message pop-up.
		try {
			waitFor5Sec.until(ExpectedConditions.or(
					ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("div[id='content'] h1"),
							"Your Account Has Been Created!"),
					ExpectedConditions.visibilityOfElementLocated(
							By.xpath("//div[@class='alert alert-danger alert-dismissible']"))));
		} catch (Exception pe) {
			try {
				waitFor5Sec.until(ExpectedConditions.or(
						ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("div[id='content'] h1"),
								"Your Account Has Been Created!"),
						ExpectedConditions.visibilityOfElementLocated(
								By.xpath("//div[@class='alert alert-danger alert-dismissible']"))));
			} catch (Exception se) {
				System.out.println(se.getMessage());
			}
		}

//		verifying the test result
		try {
			if (getTitleOfPage().equals("Your Account Has Been Created!")) {
				softAssert.assertTrue(true, "Registration Passed");
				acp.clickContinue();
				acp.clickMyAccount();
				acp.clickLogout();
			} else {
				WebElement errorMsg = registerpage.errMsg;
				System.out.println("❌ Registration failed: " + errorMsg.getText());
				Screenshot.elementScreenshot(errorMsg, caseName);
				Assert.fail("Registration Failed");
			}
		} catch (Exception e) {
			Assert.fail("Registration Failed");
		}

	}
}
