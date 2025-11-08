package listener;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.List;

import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.ImageHtmlEmail;
import org.apache.commons.mail.resolver.DataSourceUrlResolver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import utils.BaseUtil;
import utils.Screenshot;

public class MyListener implements ITestListener {
	public ExtentSparkReporter sparkReporter; // For UI of the report
	public ExtentReports extent; // populate common info on the report
	public ExtentTest test; // creating test case entries in the report and update status of the test
	public String repName;
	public String repPath;


	public void onStart(ITestContext context) {
		repName = BaseUtil.getTimeAndDateString() + "_myReport.html";
		repPath = System.getProperty("user.dir")+"\\reprots\\"+repName;
		System.out.println("onStart");
		
		sparkReporter = new ExtentSparkReporter(repPath); //specifying path of report
		
		sparkReporter.config().setDocumentTitle("Automation Report"); // Title of the report
		sparkReporter.config().setReportName("Functional Testing"); // name of the report
		sparkReporter.config().setTheme(Theme.DARK);

		// Initialize ExtentReports and attach reporter
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);

		// Set system information
		context.getCurrentXmlTest().getAllParameters()
	       .forEach((k, v) -> extent.setSystemInfo(k, v));
		
		List<String> includedGroups = context.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty()) {
		    extent.setSystemInfo("Groups", includedGroups.toString());
		}
	}
	
	public void onTestStart(ITestResult result) {
		// not implemented
	}

	public void onTestSuccess(ITestResult result) {
		System.out.println("onTestSuccess");
		test = extent.createTest(result.getName()); // create a new entry in the report
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.PASS,result.getName() + " Test case got PASSED"); //update status p/f/s
		try {
			String imgPath = Screenshot.fullPageScreenshot(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void onTestFailure(ITestResult result) {
		System.out.println("onTestFailure");
		test = extent.createTest(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.FAIL,result.getName() + " Test case got FAILED ");
		test.log(Status.INFO,result.getThrowable().getMessage());
		try {
			String imgPath = Screenshot.fullPageScreenshot(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void onTestSkipped(ITestResult result) {
		System.out.println("onTestSkipped");
		test = extent.createTest(result.getName()); // create a new entry in the report
		test.log(Status.SKIP,result.getName() + " Test case got SKIPPED "); //update status p/f/s
		test.log(Status.INFO,result.getThrowable().getMessage()); //update status p/f/s
	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// not implemented
	}

	public void onTestFailedWithTimeout(ITestResult result) {
		System.out.println("onTestFailedWithTimeout");
		onTestFailure(result);
	}

	

	public void onFinish(ITestContext context) {
		System.out.println("onFinish");
		extent.flush();
//		String pathOfExtentReport = System.getProperty("user.dir")+"\\reports\\"+repName;
		File extentReport = new File(repPath);

		try {
			Desktop.getDesktop().browse(extentReport.toURI());
		} catch (IOException e) {
			e.printStackTrace();
		}
		
//		-------SENDING MAIL FUNCTIONALITY-------
//		try {
//		    URI uri = new URI("file:///"+System.getProperty("user.dir")+"\\reports\\"+repName);
//
//		    // Create the email message
//		    ImageHtmlEmail email = new ImageHtmlEmail();
//		    email.setDataSourceResolver(new DataSourceUrlResolver(uri.toURL()));
//		    email.setHostName("smtp.googlemail.com");
//		    email.setSmtpPort(465);
//		    email.setAuthenticator(new DefaultAuthenticator("pavanoltraining@gmail.com", "password"));
//		    email.setSSLOnConnect(true);
//		    email.setFrom("pavanoltraining@gmail.com"); //Sender
//		    email.setSubject("Test Results");
//		    email.setMsg("Please find Attached Report....");
//		    email.addTo("pavankumar.busyqa@gmail.com"); //Receiver
//		    email.attach(uri.toURL(), "extent report", "please check report...");
//		    email.send(); // send the email
//		}
//		catch(Exception e)
//		{
//		    e.printStackTrace();
//		}
	}

}
