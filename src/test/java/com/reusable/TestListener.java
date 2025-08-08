package com.reusable;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;
import com.utilities.LoggerUtil;
import com.utilities.ReportUtil;
import com.utilities.TestData;
import com.utilities.TestResults;

public class TestListener implements ITestListener {
	
	static WebDriver driver = DriverManager.getDriver();
	static ExtentTest test = ReportUtil.test;
	private long startTime;
	/** The seconds. */
	long seconds;
	Map<String, String> testReultClasses = new HashMap<String, String>();
	Map<String, String> testClassesSummary = new HashMap<String, String>();

	@Override
	public void onTestStart(ITestResult result) {
		
		startTime = System.currentTimeMillis();
		startTime = System.currentTimeMillis();
		LoggerUtil.logInfo(getClass(), "Test Started: " + result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		long executionTime = System.currentTimeMillis() - startTime;
		LoggerUtil.logInfo(getClass(), "Test Case ID: " + result.getMethod().getMethodName());
		LoggerUtil.logInfo(getClass(), "Execution Time: " + executionTime + "ms");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		LoggerUtil.logInfo(getClass(), "Test Failed: " + result.getMethod().getMethodName());
		RetryAnalyzer retryAnalyzer = new RetryAnalyzer();
		
		if (retryAnalyzer.retry(result)) {
			TestResults testResults = new TestResults();
			TestData testData = new TestData();
			testResults.setResultStatus("FAIL");
			testResults.setTotalTimeTaken(seconds);
			testResults.setReasonForFailure(result.getThrowable().getMessage());
			LoggerUtil.errorLog1(getClass(), getStackTraceAsString(result.getThrowable()));
			testReultClasses.put(result.getMethod().getMethodName(), "<td style='color: red'><b>Failed</b></td>");
			testClassesSummary.put(result.getMethod().getMethodName(), testData.getTestCaseSummary());
			result.setStatus(ITestResult.SKIP);
			
		} else {
			result.setStatus(ITestResult.FAILURE);
			TestResults testResults = new TestResults();
			TestData testData = new TestData();
			testResults.setResultStatus("FAIL");
			testResults.setTotalTimeTaken(seconds);
			testResults.setReasonForFailure(result.getThrowable().getMessage());
			LoggerUtil.errorLog1(getClass(), getStackTraceAsString(result.getThrowable()));
			testReultClasses.put(result.getMethod().getMethodName(), "<td style='color: red'><b>Failed</b></td>");
			testClassesSummary.put(result.getMethod().getMethodName(), testData.getTestCaseSummary());
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		LoggerUtil.errorLog1(getClass(), getStackTraceAsString(result.getThrowable()));
		LoggerUtil.logInfo(getClass(), "Test Skipped: " + result.getMethod().getMethodName());
	}

	private String getStackTraceAsString(Throwable throwable) {
		
		StringWriter sw = new StringWriter();
		PrintWriter pw = new PrintWriter(sw);
		throwable.printStackTrace(pw);
		return sw.toString();
	}

	@Override
	public void onFinish(ITestContext context) {
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onStart(ITestContext context) {
		
	}

}
