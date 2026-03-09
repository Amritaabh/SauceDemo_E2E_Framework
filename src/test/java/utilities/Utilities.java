package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import base.BaseClass;

public class Utilities extends BaseClass{

	public static String screenshotPath;
	public static String screenshotName;

	public static void captureScreenshot() throws IOException {
		
		File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		Date d= new Date();
		SimpleDateFormat sdf= new SimpleDateFormat("yyyyMMdd_HHmmss");
		
		screenshotName= sdf.format(d) + ".png";
		
		File destFile = new File(System.getProperty("user.dir") + "/target/surefire-reports/html/" + screenshotName);
		FileHandler.copy(scrFile, destFile);
	
	}	
}
