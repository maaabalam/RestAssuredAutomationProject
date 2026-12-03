package com.api.utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportSetup {
	public ExtentSparkReporter ext;
	public ExtentReports extent;
	private static final ThreadLocal<ExtentTest> threadTest = new ThreadLocal<>();
	

	public void setTest(ExtentTest test) {
		threadTest.set(test);
	}

	public ExtentTest getTest() {
		return threadTest.get();
	}

	public void removeTest() {
		threadTest.remove();
	}

	public ExtentSparkReporter extentSparkReporter() {
		
		ext = new ExtentSparkReporter("Reports\\ExtentReport.html");

		ext.config().setDocumentTitle("API Automation Report");
		ext.config().setTheme(Theme.DARK);
		ext.config().setReportName("API Automation Report");

		return ext;
	}

	public ExtentReports setExtentReport() {
		extent = new ExtentReports();
		extent.attachReporter(ext);
		extent.setSystemInfo("Project Name", "API Automation Project");
		extent.setSystemInfo("Tester", "Alam");
		extent.setSystemInfo("Environment", "QA");
		return extent;
	}

}
