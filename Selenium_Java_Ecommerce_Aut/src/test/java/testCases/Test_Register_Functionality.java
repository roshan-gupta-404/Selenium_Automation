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

public class Test_Register_Functionality extends BaseClass {

	@Test
	public void verifyAccountRegisteration() throws InterruptedException, IOException {

		// Initializing Page objects
		HomePage homepage = new HomePage(driver);
		RegisterPage registerpage = new RegisterPage(driver);
		AccountCreatedPage acp = new AccountCreatedPage(driver);

//		Getting values from properties file
		String fName = properties.getProperty("fName");
		String lName = properties.getProperty("lName");
		String email = properties.getProperty("regEmail");
		String pass = properties.getProperty("regPass");
		String newsLetter = properties.getProperty("newsLetter");
		String privacyPolicy = properties.getProperty("subscription");
		String scenario = properties.getProperty("scenario");

		System.out.println("Executing: " + scenario);

		navigateToHomePage();

		// Navigating to registration page
		homepage.clickMyAccount();
		homepage.clickRegister();

//		Filling form
		registerpage.enterFirstName(fName);
		registerpage.enterLastName(lName);
		registerpage.enterEmail(email);
		registerpage.enterPassword(pass);

//		Scrolling and filling hidden fields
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
				Screenshot.elementScreenshot(errorMsg, scenario);
				Assert.fail("Registration Failed");
			}
		} catch (Exception e) {
			Assert.fail("Registration Failed");
		}

	}

}

