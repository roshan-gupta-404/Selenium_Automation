package utils;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import testCases.BaseClass;

public class Screenshot extends BaseUtil {
	static WebDriver driver = BaseClass.driver;	

	
	public static String fullPageScreenshot(String name) {
		String ssImgPath = System.getProperty("user.dir")+"\\screenshot\\fullPage"+getTimeAndDateString()+".png";
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		File screenshot = ts.getScreenshotAs(OutputType.FILE);
		File targetFile = new File(ssImgPath);
		screenshot.renameTo(targetFile);
		return ssImgPath;
	}
	
	public static String elementScreenshot(WebElement element, String elementName) {
		String ssImgPath = System.getProperty("user.dir")+"\\screenshot\\"+elementName+getTimeAndDateString()+".png";
		
		File screenshot = element.getScreenshotAs(OutputType.FILE);
		File targetFile = new File(ssImgPath);
		
		screenshot.renameTo(targetFile);
		return ssImgPath;
	}
}
