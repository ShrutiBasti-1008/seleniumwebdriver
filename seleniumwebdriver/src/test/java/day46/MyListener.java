package day46;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener {

	
	public void onStart(ITestContext context) {
		System.out.println("This is onStart method...test execution is started");
		//this method is executed only once on the start of test

	  }
	
	public void onTestStart(ITestResult result) {

		System.out.println("Test started.. for every test method execution");
	  }
	
	public void onTestSuccess(ITestResult result) {

		System.out.println("Test Successful");
	  }
	
	public void onTestFailure(ITestResult result) {

		System.out.println("Test failure");
	  }
	
	public void onTestSkipped(ITestResult result) {
	   System.out.println("Test Skipped");
	  }
	
	
	public void onFinish(ITestContext context) {
		System.out.println("Test finished");
	  }
}
