package base;

import java.io.File;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import utilities.Utilities;

public class CustomListeners extends BaseClass implements ITestListener, ISuiteListener{
	
	
	@Override
	public void onStart(ISuite suite) {
		
		ISuiteListener.super.onStart(suite);
		
		String folderpath= System.getProperty("user.dir")+ "/target/surefire-reports/html/";
		File reportDirectory= new File(folderpath);
		
		try {
			if (reportDirectory.exists()) {
				org.apache.commons.io.FileUtils.cleanDirectory(reportDirectory);
				System.out.println("Screenshots folder cleared for new run.");
			}
		}
		catch (Exception e){
			System.out.println("Could not clear the Screenshots folder" + e.getMessage());
			
			}
		}
	
	@Override
	public void onFinish(ISuite suite) {
		// TODO Auto-generated method stub
		ISuiteListener.super.onFinish(suite);
	}

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		try {
			Utilities.captureScreenshot();
		} catch (Exception e) {
			System.out.println("Screenshot capture failed due to: " +e.getMessage());
			e.printStackTrace();
		}	
	}
	

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		//ITestListener.super.onTestSkipped(result);
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}
	

}
