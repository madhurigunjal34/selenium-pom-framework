package TestPackage;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener extends BaseClass implements ITestListener
{

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);
		System.out.println("test started");
		try {
		driver=	(WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
		System.out.println("test succeded");
		
		try {
			String methodName=result.getMethod().getMethodName();
			driver=(WebDriver)result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
			
			screenshot(driver,methodName);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		System.out.println("test fail");
		try {
			String methodName=result.getMethod().getMethodName();
			driver=(WebDriver)result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
			
			screenshot(driver,methodName);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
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
