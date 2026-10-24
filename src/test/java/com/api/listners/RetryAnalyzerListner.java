package com.api.listners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerListner implements IRetryAnalyzer {
	private int retryCount = 0;
	private static final int MAX_RETRY_COUNT = 3;
	
	@Override
	public boolean retry(ITestResult result) {
		if(retryCount < MAX_RETRY_COUNT) {
			return true;
		}
		return false;
	}
	
}
