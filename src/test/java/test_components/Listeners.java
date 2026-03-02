package test_components;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.fasterxml.jackson.databind.deser.Deserializers.Base;

import extentReportConfiguration.ExtentReportConfiguration;

public class Listeners extends BaseTest implements  ITestListener{
	
	ExtentTest extentTest;
	
	ExtentReports  extentReports= ExtentReportConfiguration.getExtentReportObject();
	
	ThreadLocal<ExtentTest>threadTest=new ThreadLocal<ExtentTest>();
		
	@Override
	public void onTestStart(ITestResult result) {
		
		extentTest = extentReports.createTest(result.getMethod().getMethodName());
		
		threadTest.set(extentTest);

	}

	
	@Override
	public void onTestSuccess(ITestResult result) 
	{

		threadTest.get().log(Status.PASS,"test pass!");
		
		
	}

	@Override
	public void onTestFailure(ITestResult result) 
	{
		threadTest.get().log(Status.FAIL,result.getThrowable());
				
		try 
		{
			
			driver=(WebDriver)result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException | SecurityException e) 
			{

			e.printStackTrace();
			}
		
		String path=null;	
		try 
		{
			path = getScreenShot(result.getMethod().getMethodName(),driver);		
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
		
		threadTest.get().addScreenCaptureFromPath(path,result.getMethod().getMethodName());
		
	}

		
	@Override
	public void onTestSkipped(ITestResult result) {

		threadTest.get().log(Status.SKIP,"test skipped!");

		
	}

	

	

	
	@Override
	public void onFinish(ITestContext context) {
	
		extentReports.flush();

	}

	
	
	
	
	
	
	

}
