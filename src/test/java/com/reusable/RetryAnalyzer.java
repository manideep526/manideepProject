package com.reusable;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import com.utilities.ReportUtil;

public class RetryAnalyzer implements IRetryAnalyzer {
	
	Class<?> thisClass = RetryAnalyzer.class;
    private int retryCount = 0;
    private static final int maxRetryCount = 0; // Set your desired max retry count here

    @Override
    public boolean retry(ITestResult result) {
    	
        String testName = result.getMethod().getMethodName();
        ReportUtil.logInfo("Retrying test: " + testName + " attempt #" + (retryCount + 1));
        
        if (retryCount < maxRetryCount) {
            retryCount++;
            return true; // Retry the test
        }
        ReportUtil.logInfo("Max retries reached for test: " + testName);
        return false; // Don't retry the test
    }
}

