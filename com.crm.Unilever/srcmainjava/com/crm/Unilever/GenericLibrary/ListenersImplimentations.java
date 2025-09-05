package com.crm.Unilever.GenericLibrary;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplimentations extends BaseClass implements ITestListener {
	
	SeleniumUtility s = new SeleniumUtility();
	JavaUtility j =new JavaUtility();
	
	ExtentTest test;
	
	ExtentReports report;
	
	@Override
	public void onTestStart(ITestResult result) {
		String methodName=result.getName();
		test=report.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName=result.getName();
		test.log(Status.PASS, methodName+"passes");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name=result.getName();
		try {
			s.getScreenshot(driver, name);
		} 
		catch (Exception e) {
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
	}

	@Override
	public void onStart(ITestContext context) {
		String format = j.getDate();
		ExtentSparkReporter reporter=new ExtentSparkReporter("./ExtentReport/report"+format+".html");
		reporter.config().setDocumentTitle("Unilever Project");
		reporter.config().setReportName("Unilever Execution Reporter");
		reporter.config().setTheme(Theme.DARK);
		
		report =new ExtentReports();
		report.attachReporter(reporter);
		report.setSystemInfo("url", "https://localhost:8888");
		report.setSystemInfo("OS","Windows");
		report.setSystemInfo("Browser", "Chrome");
		report.setSystemInfo("Test Engineer", "Ankit Verma");
	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();
	}

}
