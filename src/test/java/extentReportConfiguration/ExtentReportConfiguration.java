package extentReportConfiguration;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportConfiguration {

	
	
public static ExtentReports getExtentReportObject()
{
		
	String path=System.getProperty("user.dir")+"\\reports\\index.html";
	
	ExtentSparkReporter reporter=new ExtentSparkReporter(path);
	
	reporter.config().setReportName("Blog Application");
	reporter.config().setDocumentTitle("Test Results");

	
	ExtentReports extentReports=new ExtentReports();
	extentReports.attachReporter(reporter);
	extentReports.setSystemInfo("Tester","Karan");
	extentReports.setSystemInfo("Browser",System.getProperty("browserName"));
	extentReports.setSystemInfo("Mode",System.getProperty("mode"));
	
	return extentReports;
	
		
}
	
	
	
	
	
	
	
	
	
	
	
	
}
