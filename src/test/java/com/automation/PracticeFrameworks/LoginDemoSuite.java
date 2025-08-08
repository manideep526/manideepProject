package com.automation.PracticeFrameworks;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.pagemanager.PageObjectManager;
import com.reusable.DriverManager;
import com.reusable.RetryAnalyzer;
import com.reusable.ReusableMethods;
import com.utilities.LoggerUtil;
import com.utilities.ReportUtil;
import com.utilities.TestResults;

public class LoginDemoSuite extends ReusableMethods {
	ReportUtil reportUtil = new ReportUtil();
	PageObjectManager pom = new PageObjectManager();
	Class<?> thisClass = LoginDemoSuite.class;
	String classID = thisClass.getSimpleName();
	public static WebDriver driver;
	public static String testcaseName;
	
	@BeforeTest(alwaysRun = true)
	public void beforeTest() throws Exception {
		
		driver = DriverManager.getDriver();
		testResult = new TestResults();
		LoggerUtil.infoLog(thisClass,
				"**********************Test Started:" + classID + "*************************************");
		System.out.println("Testcases execution is started");
		ReportUtil.reportMemoryUsage(driver, "During Test");
		ReportUtil.startReport("Reports/" + classID+ generateStringFromDateAndMinute() + ".html");
		
	}
	
	@BeforeMethod(alwaysRun = true)
	public void beforeMethod(Method method) {
		
		testcaseName = method.getName();
		System.out.println("Testcase started: "+testcaseName);

	}

	
	/*
	@DataProvider(name = "login")
	public Iterator<Object[]> login() {

		List<Map<String, String>> dataList = dataSupplier("Demo");

		List<Object[]> dataArray = new ArrayList<>();
		for (Map<String, String> dataMap : dataList) {
		Object[] data = new Object[]{dataMap};
		dataArray.add(data);
		}

		return dataArray.iterator();
		}
	*/
	
	
	
	
	
	
	@DataProvider(name = "validLoginData")
	public Iterator<Object[]> validLoginData() {
	    return getFilteredData("Demo", "valid");
	}

	@DataProvider(name = "invalidLoginData")
	public Iterator<Object[]> invalidLoginData() {
	    return getFilteredData("Demo", "invalid");
	}

	/*
	private Iterator<Object[]> getFilteredData(String sheetName, String filterType) {
	    List<Map<String, String>> dataList = dataSupplier(sheetName);
	    List<Object[]> dataArray = new ArrayList<>();

	    for (Map<String, String> dataMap : dataList) {
	        if (dataMap.get("scenarioType").equalsIgnoreCase(filterType)) {
	            dataArray.add(new Object[]{dataMap});
	        }
	    }

	    return dataArray.iterator();
	}
	*/
	
	
	
	/*
	private Iterator<Object[]> getFilteredData(String sheetName, String filterType) {
	    List<Map<String, String>> dataList = dataSupplier(sheetName);
	    List<Object[]> dataArray = new ArrayList<>();

	    for (Map<String, String> dataMap : dataList) {
	        String scenario = dataMap.get("scenarioType");
	        if (scenario != null && scenario.equalsIgnoreCase(filterType)) {
	            dataArray.add(new Object[]{dataMap});
	        }
	    }
	    return dataArray.iterator();
	}
	*/
	
	private Iterator<Object[]> getFilteredData(String sheetName, String filterType) {
	    List<Map<String, String>> dataList = dataSupplier(sheetName);
	    List<Object[]> dataArray = new ArrayList<>();

	    for (Map<String, String> dataMap : dataList) {
	        System.out.println("Row: " + dataMap); // DEBUG print
	        String scenario = dataMap.get("scenarioType"); // spelling must match header!
	        if (scenario != null && scenario.equalsIgnoreCase(filterType)) {
	            dataArray.add(new Object[]{dataMap});
	        }
	    }

	    System.out.println("Total filtered data for [" + filterType + "]: " + dataArray.size());
	    return dataArray.iterator();
	}


	
	
	
	/*
	@Test(priority = 1, dataProvider = "validLoginData", retryAnalyzer = RetryAnalyzer.class)
	public void validLogin(Map<String, String> map) throws Exception {
	    ...
	}

	@Test(priority = 2, dataProvider = "invalidLoginData", retryAnalyzer = RetryAnalyzer.class)
	public void invalidLogin(Map<String, String> map) throws Exception {
	    ...
	}
	*/



	@Test(priority = 1, enabled = true, groups = {"demo"}, dataProvider = "validLoginData", retryAnalyzer = RetryAnalyzer.class)

	public void validLogin(Map<String, String> map) throws Exception {
		try {
	
			ReportUtil.createTest("validLogin");
			System.out.println(map.get("url"));

			// ------------------------//--------Code for method starts here---------
			
			pom.getLoginDemoPage(driver).loginWithValidCredentials(driver, map, thisClass);
			
			System.out.println("Valid Login test case is Passed with Valid Credentials");

			// ---------------------------//--------Code for method ends here---------

			ReportUtil.logInfo("Login test executed successfully.");
		} catch (SkipException skip) {
			testException = skip;
			// throw skip;
		} catch (Exception e) {
			String imagePath = takeScreenshot(driver, classID);
			testResult.setFailedScreenShotReference(imagePath);
			ReportUtil.attachScreenshot(ReportUtil.test, imagePath, true);

			throw e;

		}
	}
	
	@Test(priority = 2, enabled = true, groups = {"practice"}, dataProvider = "invalidLoginData", retryAnalyzer = RetryAnalyzer.class)

	public void invalidLogin(Map<String, String> map) throws Exception {

		try {
	
			ReportUtil.createTest("invalidLogin");
			System.out.println(map.get("url"));

			// ------------------------//--------Code for method starts here---------
			
			pom.getLoginDemoPage(driver).loginWithInvalidCredentials(driver, map, thisClass);
			
			System.out.println("Invalid Login test case is Passed with Valid Credentials");

			// ---------------------------//--------Code for method ends here---------

			ReportUtil.logInfo("Login test executed successfully.");
		} catch (SkipException skip) {
			testException = skip;
			// throw skip;
		} catch (Exception e) {
			String imagePath = takeScreenshot(driver, classID);
			testResult.setFailedScreenShotReference(imagePath);
			ReportUtil.attachScreenshot(ReportUtil.test, imagePath, true);

			throw e;

		}
	}
	
	@AfterMethod(alwaysRun = true)
	public void afterMethod(ITestResult testResult) throws Exception {
	    resettData();
	}
	
	@AfterTest(alwaysRun = true)
	public void closeBrowser() {
	    ReportUtil.endReport();
	    driver.quit();
	}


	
}
