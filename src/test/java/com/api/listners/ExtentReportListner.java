package com.api.listners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.api.utility.ExtentReportSetup;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class ExtentReportListner implements ITestListener {
	ExtentReportSetup extentReportSetup = new ExtentReportSetup();
	
	public void onStart(ITestContext context) {
		System.out.println("Test suite started: " + context.getName());
		extentReportSetup.extentSparkReporter();
		extentReportSetup.setExtentReport();
	}

	public void onTestStart(ITestResult result) {
		System.out.println("Test case started: " + result.getName());
		ExtentTest test2 = extentReportSetup.extent.createTest(result.getName());
		extentReportSetup.setTest(test2);
	}

	public void onTestSuccess(ITestResult result) {
		System.out.println("Test case passed: " + result.getName());
		extentReportSetup.getTest().log(Status.PASS, "Test case passed: " + result.getName());
		extentReportSetup.removeTest();
	}

	public void onTestFailure(ITestResult result) {
		System.out.println("Test case failed: " + result.getName());
		extentReportSetup.getTest().log(Status.FAIL, "Test case failed: " + result.getName());
		extentReportSetup.getTest().log(Status.FAIL, "Test case failed reason: " + result.getThrowable());
		extentReportSetup.removeTest();
	}

	public void onTestSkipped(ITestResult result) {
		System.out.println("Test case skipped: " + result.getName());
		extentReportSetup.setTest(extentReportSetup.extent.createTest(result.getName()));
		extentReportSetup.getTest().log(Status.SKIP, "Test case skipped: " + result.getName());
		extentReportSetup.removeTest();
	}

	public void onFinish(ITestContext context) {
		System.out.println("Test suite finished: " + context.getName());
		extentReportSetup.extent.flush();
	}
}
