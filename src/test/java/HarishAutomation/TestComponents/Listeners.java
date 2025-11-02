package HarishAutomation.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import HarishAutomation.resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener{
	
	   ExtentTest test;
	   ExtentReports extent = ExtentReporterNG.getReportObject();
	   //test, test due to concurrency issue video- 178 we are using here Threading concept, with the help of ThreadLocal we are making test object thread safe.
	   //When you are running test object running concurrently each test object creation it's own thread.
	   ThreadLocal<ExtentTest> extentTest = new ThreadLocal();
	   @Override
	    public void onTestStart(ITestResult result) {	
		  
		 test =  extent.createTest(result.getMethod().getMethodName());   
		 extentTest.set(test); //providing unique thread id 
	    }
	   
	    @Override
	    public void onTestSuccess(ITestResult result) {
	    	
	    	extentTest.get().log(Status.PASS,"Test Passed");
	    }

	   @Override
	    public void onTestFailure(ITestResult result) {
	    	
		   extentTest.get().fail(result.getThrowable());              //on test failure print failure message as well
	       
	       try {                                         //providing life to the driver here and further driver object is passed to getScreenshot method
			driver = (WebDriver) result .getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {
			e.printStackTrace();
		}
	        
	       String filePath = null;
	    
		try {
			filePath = getScreenshot(result.getMethod().getMethodName(), driver);     // (result.getMethod().getMethodName())-> test case name
		} catch (IOException e) {
			
			e.printStackTrace();
		}                                                 
		extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
	       
	    }
	 
	    @Override
	    public void onTestSkipped(ITestResult result) {
	       
	    }

	
	    @Override
	    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	        // This method is generally not used often.  
	    }

	   
	    @Override
	    public void onStart(ITestContext context) {
	        
	    }

	    @Override
	    public void onFinish(ITestContext context) {
	        extent.flush();                               //responsible for bring generted Extent Report on the screen 
	    }
	
}
