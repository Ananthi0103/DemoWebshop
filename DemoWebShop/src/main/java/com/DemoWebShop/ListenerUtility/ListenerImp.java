package com.DemoWebShop.ListenerUtility;

import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.DemoWebShop.Webdriverutility.Utility;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenerImp implements ITestListener, ISuiteListener {
	public ExtentReports report;
	public ExtentTest test ;
	@Override
	public void onStart(ISuite suite) {
		// TODO Auto-generated method stub
		System.out.println("Report Configuration");
		// spark report config
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report"+time+".html");
		spark.config().setDocumentTitle("Erp test suite results");
		spark.config().setReportName("Erp report");
		spark.config().setTheme(Theme.DARK);
		// add env info& create test
		 report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-10");
		report.setSystemInfo("Browser", "Chrome-100");

	}

	@Override
	public void onFinish(ISuite suite) {
		// TODO Auto-generated method stub
		report.flush();
		System.out.println("Report Backup");
	}

	@Override
	public void onTestStart(ITestResult result) {
		result.getName();
		// TODO Auto-generated method stub
		System.out.println("======= " + result.getMethod().getMethodName() + "=start===");
		//to capture testcasename we used result.continue...
		 test = report.createTest(result.getMethod().getMethodName());
		 Utility.setTest(test);

		test.log(Status.INFO, result.getMethod().getMethodName()+"=>started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("======= " + result.getMethod().getMethodName() + "=end===");
		test.log(Status.PASS, result.getMethod().getMethodName()+"=>passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		// to cpature testcasename
		String testName = result.getName();
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		TakesScreenshot t = (TakesScreenshot)Utility.getdriver();
		 String filepath=t.getScreenshotAs(OutputType.BASE64);
		//instead of store screenshot in localfile store in advance report
		 //filename as testcasename
		 test.addScreenCaptureFromBase64String(filepath,testName+"_"+time);
		/*
		 * File src = t.getScreenshotAs(OutputType.FILE); // testcasename will be
		 * screenshot name File dest = new File("./Screenshots/" + testName + "+" + time
		 * + ".png"); try { FileHandler.copy(src, dest); } catch (IOException e) { //
		 * TODO Auto-generated catch block e.printStackTrace(); }
		 */
		test.log(Status.FAIL, result.getName()+"=>failed");
	}
	
	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub

	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub

	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
	}

}
