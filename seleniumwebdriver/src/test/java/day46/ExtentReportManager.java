package day46;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class ExtentReportManager implements ITestListener{

	public ExtentSparkReporter sparkReporter; // helps to create look and feel of report(UI) 
	public ExtentTest test;// creating test case entries in the report and updating the status of the test method
	public ExtentReports extent; //populate common information of the report
	
	
	public void onStart(ITestContext context) {
		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/myReport.html");//specify the location of the report
		sparkReporter.config().setDocumentTitle("Automation Report");  //title of the report 
		sparkReporter.config().setReportName("Functional Testing");  //name of the report
		sparkReporter.config().setTheme(Theme.STANDARD);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		
		extent.setSystemInfo("Computer Name", "localhost");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("Tester Name", "Shruti");
		extent.setSystemInfo("Browser Name", "chrome");
		
	}
	
	public void  onTestSuccess(ITestResult result) {
		
		
		test =extent.createTest(result.getName()); //create a new entry in the report
		test.log(Status.PASS, "Tests case Passed cause is :"+result.getName()); //update status p/f/s
		
	}

	public void onTestFailure(ITestResult result) {
		test =extent.createTest(result.getName());
		test.log(Status.FAIL, "Tests case failed is :"+result.getName());
		test.log(Status.FAIL, "Tests case failed cause is :"+result.getThrowable());  // to handle any exceptions
	}
	
	public void onTestSkipped(ITestResult result) {
		
		test =extent.createTest(result.getName()); //create a new entry in the report
		test.log(Status.SKIP, "Tests case skipped cause is :"+result.getName()); //update status p/f/s
		
		  }
	
	public void onFinish(ITestContext context) {
		extent.flush();
	}
	
}
