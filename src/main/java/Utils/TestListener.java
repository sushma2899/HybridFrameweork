package Utils;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;



public class TestListener implements ITestListener{
	
	 @Override
	    public void onTestFailure(ITestResult result) {
	      
		 WebDriver driver =
		            (WebDriver) result.getTestContext().getAttribute("driver");

	        try {
	            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	            FileUtils.copyFile(src,
	                    new File("./screenshots/" + result.getName() + ".png"));
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Test Started"+result.getName());
	}
	
	public void onTestFinish(ITestResult result) {
		System.out.println("Test finished"+result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test is passed"+result.getMethod().getMethodName());
	}
	
	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test is skipped"+result.getMethod().getMethodName());
	}
}
