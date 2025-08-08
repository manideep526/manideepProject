package com.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import com.aventstack.extentreports.MediaEntityBuilder;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.util.ArrayList;
import java.util.Collections;

public class ReportUtil {
	
	protected static Class<?> className = ReportUtil.class;
   // private WebDriver driver;
    public static ExtentReports extent;
    public static ExtentTest test;
    public static ExtentSparkReporter spark;
    private static List<Double> memoryUsageList = new ArrayList<>();
    public static String UsageMemory;
    
    public static void reportMemoryUsage(WebDriver driver, String message) {
        try {
            // Check if the current window handle is still valid
            if (driver.getWindowHandles().size() > 0) {
                // Get memory usage directly from window.performance.memory
                Long usedJSHeapSize = (Long) ((JavascriptExecutor) driver)
                        .executeScript("return window.performance.memory.usedJSHeapSize");
                Double usedMB = usedJSHeapSize / (1024.0 * 1024.0); // Convert bytes to MB
                memoryUsageList.add(usedMB); // Add memory usage value to the list
                UsageMemory = usedMB + " MB ";
                LoggerUtil.logInfo(className, UsageMemory);
            } else {
                LoggerUtil.logInfo(className, "No active window found. Skipping memory usage report.");
            }
        } catch (Exception e) {
            LoggerUtil.errorLog1(className, e.getLocalizedMessage());
        }
    }


    @SuppressWarnings("deprecation")
    public static void startReport(Class<?> ClassName,String reportPath,TestData testData) {
    	 spark = new ExtentSparkReporter(reportPath);
         spark.config().setDocumentTitle("Automation Report");
         spark.config().setReportName("Seller Cloud");
         spark.config().setTheme(Theme.STANDARD);
        

         extent = new ExtentReports();
         extent.attachReporter(spark);

    	    // Get the current time as the start time
    	    Date startTime = new Date();
    	    String startTimeString = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(startTime);

    	    extent.setSystemInfo("Host Name: ", "Local Host");
    	    extent.setSystemInfo("OS: ", "Windows 10");
    	    extent.setSystemInfo("Tester Name: ", "Dinesh Kumar");
    	    extent.setSystemInfo("Browser: ", "Chrome");
    	    extent.setSystemInfo(ClassName.getSimpleName()+" Memory Usage at During Test: ", UsageMemory);
    	    extent.setSystemInfo(ClassName.getSimpleName()+" Estimated time: ", testData.estimatedExecutionTime());
    	    extent.setSystemInfo("Start Time : ", startTimeString);

	}
   
    public static List<Double> getMemoryUsageList() {
        return memoryUsageList;
    }
	
	public static void analyzeMemoryUsage(List<Double> memoryUsageList) {
        if (memoryUsageList.isEmpty()) {
        	LoggerUtil.logInfo(className,"Memory usage list is empty. No data to analyze.");
            return;
        }
        
        // Calculate maximum memory usage
        double maxMemoryUsage = Collections.max(memoryUsageList);
        LoggerUtil.logInfo(className,"Maximum Memory Usage: " + maxMemoryUsage + " MB");

        // Calculate minimum memory usage
        double minMemoryUsage = Collections.min(memoryUsageList);
        LoggerUtil.logInfo(className,"Minimum Memory Usage: " + minMemoryUsage + " MB");

        // Calculate average memory usage
        double totalMemoryUsage = 0;
        for (double memoryUsage : memoryUsageList) {
            totalMemoryUsage += memoryUsage;
        }
        double averageMemoryUsage = totalMemoryUsage / memoryUsageList.size();
        LoggerUtil.logInfo(className,"Average Memory Usage: " + averageMemoryUsage + " MB");

        // Calculate total memory usage
        LoggerUtil. logInfo(className,"Total Memory Usage: " + totalMemoryUsage + " MB");

        // Optionally, you can perform further analysis or actions based on these values
    }
	public static void createnote() {

	}

	public static void createTest(String testName) {
		test = extent.createTest(testName);
	}

	public static void logInfo(String message) {
		test.log(Status.INFO, message);
	}

	public static void logError(String message) {
		test.log(Status.FAIL, message);
	}

//Add more methods as per your reporting requirements

	public static void endReport(String methodName) {
	    // Get the current time as the start time
	    Date startTime = new Date();
	    String EndTimeString = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(startTime);
		extent.setSystemInfo(methodName+" End Time : ", EndTimeString);
		
		
		extent.flush();
		
	}

//Attach a screenshot to the ExtentTest instance
	public static void attachScreenshot(ExtentTest test, String base64EncodedImage, boolean isTestFailed) throws IOException {
	    if (isTestFailed) {
	        test.fail("Test Failed - Screenshot: ", MediaEntityBuilder.createScreenCaptureFromBase64String(base64EncodedImage).build());
	    } else {
	        test.pass("Screenshot: ", MediaEntityBuilder.createScreenCaptureFromBase64String(base64EncodedImage).build());
	    }
	}

	public static String takeScreenshot(WebDriver driver) throws IOException {
		String TimeStamp = new SimpleDateFormat("MMMddHHmmss").format(new Date());
		String path = new File("").getAbsolutePath();

		path = path + getValue("screenshotPath") + "\\" + TimeStamp + ".jpg";
		// Take screenshot and store as a file format
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File des = new File(path);
		// now copy the screenshot to desired location using copyFile //method
		FileUtils.copyFile(src, des);
		return path;
	}

	public static String getValue(String key) {
		String path = new File("").getAbsolutePath();

		File file = new File(path + "/src/main/resources/config.properties");
		FileInputStream fileInput = null;
		try {
			fileInput = new FileInputStream(file);
		} catch (Exception e) {
			LoggerUtil.errorLog(ReportUtil.class, e.getMessage(), e);
		}
		Properties prop = new Properties();

		try {
			prop.load(fileInput);
		} catch (Exception e) {
			LoggerUtil.errorLog(ReportUtil.class, e.getMessage(), e);
		}

		return prop.getProperty(key);

	}

	public static void stepError(ExtentTest test, String stepName, Throwable t, WebDriver driver) throws IOException {
		// Log the error message with stack trace
		String errorMessage = stepName + ": " + t.getMessage();
		String stackTrace = getFormattedStackTrace(t);
		String fullErrorMessage = errorMessage + "\n" + stackTrace;
		test.log(Status.FAIL, MarkupHelper.createLabel(fullErrorMessage, ExtentColor.RED).getMarkup());

		// Take a screenshot and attach it to the report
		String screenshotPath = takeScreenshot(driver);
		test.fail("Screenshot", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
	}

	private static String getFormattedStackTrace(Throwable t) {
		StringWriter sw = new StringWriter();
		PrintWriter pw = new PrintWriter(sw);
		t.printStackTrace(pw);
		return sw.toString();
	}
	
	  public static void startReport(String reportPath) {
		  
		   	    spark = new ExtentSparkReporter(reportPath);
		        spark.config().setDocumentTitle("Automation Report");
		        spark.config().setReportName("KCF Core Scenarios");
		        spark.config().setTheme(Theme.STANDARD);

		        extent = new ExtentReports();
		        extent.attachReporter(spark);

		   	    // Get the current time as the start time
		   	    Date startTime = new Date();
		   	    String startTimeString = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(startTime);

		   	    extent.setSystemInfo("Host Name: ", "Local Host");
		   	    extent.setSystemInfo("OS: ", "Windows 10");
		   	    extent.setSystemInfo("Tester Name: ", "Dinesh Kumar");
		   	    extent.setSystemInfo("Browser: ", "Chrome");
		   	    extent.setSystemInfo("Start Time : ", startTimeString);

			}
	
	
	public static void endReport() {
	    // Get the current time as the start time
	    Date startTime = new Date();
	    String EndTimeString = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(startTime);
		extent.setSystemInfo("End Time : ", EndTimeString);
		extent.flush();
	}

   
   
}