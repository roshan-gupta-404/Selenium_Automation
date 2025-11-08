package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;

public class Test_Login_Functionality extends BaseClass {

	@Test
	public void verifyLoginFunctionality() {
		logger.info("****** Starting TC001_Login_Functionality_Test*******");
		try {
			// User Cred
			String email = properties.getProperty("loginEmail");
			String pass = properties.getProperty("loginPass");
			
			login(email, pass);

//    		 Verifying whether registration was successful or not.
			try {
				
				waitFor5Sec.until(ExpectedConditions.or(ExpectedConditions.titleIs("My Account"), ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@class='alert alert-danger alert-dismissible']"))));
			} catch (Exception pe) {
				try {
					System.out.println("hi");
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
					System.out.println("logged in");
					Assert.assertTrue(true,"logged in");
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
	
//	SIMPLE LOGIN FUNCTION
	public void login(String email, String pass) {
		try {
			// Initializing page objects
			HomePage homepage = new HomePage(driver);
			LoginPage loginpage = new LoginPage(driver);

			navigateToHomePage();

			// Navigating to registration page
			homepage.clickMyAccount();
			homepage.clickLogin();

			// Filling form
			loginpage.enterEmail(email);
			loginpage.enterPassword(pass);
			loginpage.clickLogin();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
}
