package com.utility;

import org.testng.ITestListener;


import org.testng.ITestContext;



import org.testng.ITestResult;
 
import com.aventstack.extentreports.ExtentReports;

import com.aventstack.extentreports.ExtentTest;

import com.aventstack.extentreports.Status;
 
public class ExtentTestNGListener implements ITestListener {
 
	private static ExtentReports extent = ExtentReport.getInstance();

	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
 
	@Override

	public void onTestStart(ITestResult result) {

		ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());

		test.set(extentTest);

	}
 
	@Override

	public void onTestSuccess(ITestResult result) {

		test.get().log(Status.PASS, "Test Passed");

	}
 
	@Override

	public void onTestFailure(ITestResult result) {

		test.get().log(Status.FAIL, result.getThrowable());

		String screenshot = ScreenshotUtil.take(result.getMethod().getMethodName());

		if (screenshot != null)

			test.get().addScreenCaptureFromPath(screenshot);

	}
 
	@Override

	public void onTestSkipped(ITestResult result) {

		test.get().log(Status.SKIP, "Test Skipped");

	}
 
	@Override

	public void onFinish(ITestContext context) {

		extent.flush();

	}
 
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

	}
 
	public void onStart(ITestContext context) {

	}
 
}

 
