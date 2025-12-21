package TestPackage;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class MyListener extends BaseClass implements ITestListener
{
	
	ExtentReports report = extentReportObj();
	ExtentTest test;
	ThreadLocal<ExtentTest> thread = new ThreadLocal<>();

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);
		String testName=result.getMethod().getMethodName();
		System.out.println("test started");
		test=report.createTest(testName);
		thread.set(test);
		thread.get().info("test is started");
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
		System.out.println("test succeded");
		thread.get().pass("test is pass");
		
		try {
			String testname=result.getMethod().getMethodName();
			driver=(WebDriver)result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
			String path=screenshot(driver, testname).getAbsolutePath();
			thread.get().addScreenCaptureFromPath(path);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		report.flush();
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		System.out.println("test fail");
		thread.get().fail("test is failed");
		try {
			String testName=result.getMethod().getMethodName();
			driver=(WebDriver)result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
			String path=screenshot(driver, testName).getAbsolutePath();
			thread.get().addScreenCaptureFromPath(path);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		report.flush();
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
		System.out.println("test skipp");
		try {
			String methodName=result.getMethod().getMethodName();
			driver=(WebDriver)result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
			
			screenshot(driver,methodName);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
