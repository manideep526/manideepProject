package com.reusable;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

import org.apache.commons.io.FileUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.automation.PracticeFrameworks.LoginLocators;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.reusable.ReusableMethods.WaitType;
import com.utilities.LoggerUtil;
import com.utilities.ReportUtil;
import com.utilities.TestData;
import com.utilities.TestResults;

public class ReusableMethods extends DriverManager {

	public static Exception testException;
	public static String DriverFocus;
	public static TestData testData;
	public static TestResults testResult;
	public static Sheet sheet;
	public static Class<?> className = ReusableMethods.class;
	public static WebDriver driver;

	public ReusableMethods() {
		
		driver = DriverManager.getDriver();  // Get the driver instance from DriverManager
	}

	public static void enterUrl(String url) throws InterruptedException {

		driver.get(url);
		driver.manage().window().maximize();
		executionDelay(5000);
	}

	public static void navigateToUrl(String url) throws InterruptedException {

		driver.navigate().to(url);
		driver.manage().window().maximize();
		executionDelay(5000);
	}

	public static void sendKeysBy(By locator, String testData, String message, Class<?> className) {

		WebElement element = driver.findElement(locator);
		element.sendKeys(testData);
		LoggerUtil.logInfo(className, message);
	}

	public static void clearAndsendKeysBy(By locator, String testData, String message, Class<?> className) {

		driver.findElement(locator).clear();
		driver.findElement(locator).sendKeys(testData);
		LoggerUtil.logInfo(className, message);
	}

	public static void clearAndsendKeys(WebElement element, String testData, String message, Class<?> className) {

		element.clear();
		element.sendKeys(testData);
		LoggerUtil.logInfo(className, message);
	}

	public static void sendKeysByActions(WebElement element, String testData, String message, Class<?> className) {

		Actions act = new Actions(driver);
		act.sendKeys(element, testData).build().perform();
		LoggerUtil.logInfo(className, message);
	}

	public static void clickAndSendkeysBy(By locator, String testData, String Message, Class<?> className) {

		Actions act = new Actions(driver);
		act.click(driver.findElement(locator)).sendKeys(testData).build().perform();
		LoggerUtil.logInfo(className, Message);
	}

	public static void clearAndsendKeysByActions(WebElement element, String testData, String message,
			Class<?> className) throws InterruptedException {

		Actions act = new Actions(driver);
		act.click(element).build().perform();
		executionDelay(2500);
		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).build().perform();
		executionDelay(2500);
		act.sendKeys(Keys.DELETE).build().perform();
		executionDelay(2500);
		act.sendKeys(testData).build().perform();
		LoggerUtil.logInfo(className, message);
	}

	public static void clearAndEnterValueByAction(WebElement element, String testData, String message,
			Class<?> className) throws Exception {

		Actions act = new Actions(driver);
		act.click(element);
		act.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE).build().perform();
		executionDelay(5000);
		act.sendKeys(testData).build().perform();
		executionDelay(5000);
		LoggerUtil.logInfo(className, message);
	}

	public static void clearAndEnterLocatorValueByAction(By locator, String testData, String message,
			Class<?> className) throws Exception {

		Actions act = new Actions(driver);
		act.click(driver.findElement(locator)).build().perform();
		executionDelay(2500);
		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).build().perform();
		executionDelay(2500);
		act.sendKeys(Keys.DELETE).build().perform();
		executionDelay(2500);
		act.sendKeys(testData).build().perform();
		alert_Accept();
		LoggerUtil.logInfo(className, message);
	}

	public static void clearAndPerformEnterValueByAction(By locator, String testData, String message,
			Class<?> className) throws Exception {

		Actions act = new Actions(driver);
		act.click(driver.findElement(locator)).perform();
		act.sendKeys(testData).perform();
		executionDelay(5000);
		LoggerUtil.logInfo(className, message);
	}

	public static void setElementValueWithJS(WebElement element, String testData, String Message, Class<?> className) {

		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].value = arguments[1];", element, testData);
		LoggerUtil.logInfo(className, Message);
	}

	public static Object setByValueWithJS(By locator, String testData, String Message, Class<?> className) {

		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		Object executeScript = jsExecutor.executeScript("arguments[0].value = arguments[1];",
				driver.findElement(locator), testData);
		LoggerUtil.logInfo(className, Message);
		return executeScript;
	}

	public static void elementClick(WebElement element, String message, Class<?> className) {

		element.click();
		LoggerUtil.logInfo(className, message);
	}

	public static void elementClickBy(By locator, String message, Class<?> className) throws Exception {

		driver.findElement(locator).click();
		LoggerUtil.logInfo(className, message);
	}
	
	public static void performClickOperationByAction(WebElement element, String message,
			Class<?> className) throws InterruptedException {

		Actions act = new Actions(driver);
		act.click(element).build().perform();
		LoggerUtil.logInfo(className, message);
	}

	public static void clickByKeysActions(WebElement element, String message, Class<?> className) {

		Actions act = new Actions(driver);
		act.sendKeys(element, Keys.ENTER).build().perform();
		LoggerUtil.logInfo(className, message);
	}
	
	public static void performClickOperationByLocatorAction(By locator, String message,
			Class<?> className) throws InterruptedException {

		try {
			Actions act = new Actions(driver);
			act.click(driver.findElement(locator)).build().perform();
			LoggerUtil.logInfo(className, message);

		} catch (Exception e) {
			try {
				elementClickBy(locator, message, className);
				LoggerUtil.logInfo(className, message);

			} catch (Exception l) {
				l.printStackTrace();

			}
		}
	}

	public static void ClickElementValueWithJS(WebElement element, String Message, Class<?> className) {

		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].click();", element);
		LoggerUtil.logInfo(className, Message);
	}

	public static void ClickElementByValueWithJS(By locator, String Message, Class<?> className) {

		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].click();", driver.findElement(locator));
		LoggerUtil.logInfo(className, Message);
	}

	public static void checkIsSelectedAndClick(WebElement checkbox, String Message, Class<?> className) {

		if (!checkbox.isSelected()) {
			checkbox.click();
			LoggerUtil.logInfo(className, Message);
			
		} else {
			LoggerUtil.logInfo(className, checkbox+" is already selected");
		}
	}

	public static void doubleClickByActions(WebElement element, String message, Class<?> className) {

		Actions act = new Actions(driver);
		act.doubleClick(element).build().perform();
		LoggerUtil.logInfo(className, message);
	}

	public static void doubleClickValueWithJS(WebElement element, String Message, Class<?> className) {

		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript(
				"var event = new MouseEvent('dblclick', { 'view': window, 'bubbles': true, 'cancelable': true });"
						+ "arguments[0].dispatchEvent(event);",
				element);
		LoggerUtil.logInfo(className, Message);
	}

	public static void doubleClickByValueWithJS(By locator, String Message, Class<?> className) {

		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript(
				"var event = new MouseEvent('dblclick', { 'view': window, 'bubbles': true, 'cancelable': true });"
						+ "arguments[0].dispatchEvent(event);",
				driver.findElement(locator));
		LoggerUtil.logInfo(className, Message);
	}

	public static void scrollAndClick(WebDriver driver, By locator, String Message, Class<?> className) {

		try {
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
					driver.findElement(locator));
			ClickElementByValueWithJS(locator, Message, className);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void mouseHoverAction(WebElement element, String message, Class<?> className) {

		Actions act = new Actions(driver);
		act.moveToElement(element).build().perform();
		LoggerUtil.logInfo(className, message);
	}

	public static void performEnterOperationByLocaterAction(By locator) {

		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(locator)).sendKeys("\n").build().perform();

	}

	public static void performEnterOperationByAction(WebElement element) {

		Actions act = new Actions(driver);
		act.moveToElement(element).sendKeys("\n").build().perform();

	}

	public static void maximizeWindow() {

		driver.manage().window().maximize();
	}

	public void close() {

		driver.close();
	}

	public static void quit() {

		driver.quit();
	}

	public static void executionDelay(int duration) throws InterruptedException {
		
		Thread.sleep(duration);
	}

	public static String getAttributeValue(WebElement element, String attribute) {
		
		return element.getAttribute(attribute);
	}

	public static void clearElement(WebElement element, String Message, Class<?> className) {

		element.clear();
		LoggerUtil.logInfo(className, Message);
	}
	
	public void clearLocator(By locator, String Message, Class<?> className) {

		driver.findElement(locator).clear();
		LoggerUtil.logInfo(className, Message);
	}

	public static void clearWithJavaScript(By locator, String Message, Class<?> className) {

		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].value = '';", driver.findElement(locator));
		LoggerUtil.logInfo(className, Message);
	}

	public void clearWithActions(By locator, String Message, Class<?> className) {

		Actions act = new Actions(driver);
		act.click(driver.findElement(locator)).sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE).build().perform();
		LoggerUtil.logInfo(className, Message);
	}

	public void clearWithRobot(By locator, String Message, Class<?> className) throws AWTException {

		driver.findElement(locator).click();
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_A);
		robot.keyRelease(KeyEvent.VK_A);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_DELETE);
		robot.keyRelease(KeyEvent.VK_DELETE);
		LoggerUtil.logInfo(className, Message);
	}

	public void clearWithSendKeys(WebDriver driver, By locator, String Message, Class<?> className) {

		driver.findElement(locator).sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
		LoggerUtil.logInfo(className, Message);
	}

	public static Object getElementValueWithJS(String id, String Message, Class<?> className) {

		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		Object executeScript = jsExecutor.executeScript("return document.getElementById('" + id + "').value;");
		LoggerUtil.logInfo(className, Message);
		return executeScript;
	}

	public void selectByVisibleText(By dropdownLocator, String visibleText, String Message, Class<?> className) {

		Select dropdown = new Select(driver.findElement(dropdownLocator));
		dropdown.selectByVisibleText(visibleText);
		LoggerUtil.logInfo(className, Message);
	}

	public void actionSelectByVisibleText(By dropdownLocator, String visibleText, String Message, Class<?> className) {

		WebElement dropdownElement = driver.findElement(dropdownLocator);
		dropdownElement.click();
		Actions act = new Actions(driver);
		act.moveToElement(dropdownElement).click().sendKeys(visibleText).perform();
	}

	public static void handleDropdownElements(WebElement element, String how, String value, String message,
			Class<?> className) {

		Select drpSel = new Select(element);

		if (how.equalsIgnoreCase("value")) {
			drpSel.selectByValue(value);

		} else if (how.equalsIgnoreCase("text")) {
			drpSel.selectByVisibleText(value);

		} else if (how.equalsIgnoreCase("index")) {
			int intValue = Integer.parseInt(value);
			drpSel.selectByIndex(intValue);
		}
		LoggerUtil.logInfo(className, message);

	}

	public static List<String> getTotalDropDownElements(WebElement element, String message, Class<?> className) {

		List<String> dropdownValues = new ArrayList<>();
		waitForElementToBeVisible(element, 5000);
		Select drpSel = new Select(element);
		List<WebElement> listElements = drpSel.getOptions();

		for (WebElement ele : listElements) {

			String txt = ele.getText();
			dropdownValues.add(txt);

		}
		LoggerUtil.logInfo(className, message);

		return dropdownValues;

	}

	public static void switchToFirstTab(WebDriver driver) {

		Set<String> windowHandles = driver.getWindowHandles();
		String[] handlesArray = new String[windowHandles.size()];
		handlesArray = windowHandles.toArray(handlesArray);
		String firstTab = handlesArray[0];
		driver.switchTo().window(firstTab);
	}

	public static void openNewTab() {

		((JavascriptExecutor) driver).executeScript("window.open()");
	}

	public static void switchToSecondTab(WebDriver driver) {

		Set<String> windowHandles = driver.getWindowHandles();
		String[] handlesArray = new String[windowHandles.size()];
		handlesArray = windowHandles.toArray(handlesArray);

		if (handlesArray.length >= 2) {
			String secondTab = handlesArray[1];
			driver.switchTo().window(secondTab);

		} else {
			openNewTab();

		}

	}

	public static void switchToSecondTabAndClose(WebDriver driver) {

		Set<String> windowHandles = driver.getWindowHandles();
		String[] handlesArray = new String[windowHandles.size()];
		handlesArray = windowHandles.toArray(handlesArray);

		if (handlesArray.length >= 2) {
			String secondTab = handlesArray[1];
			try {
				driver.switchTo().window(secondTab);
				LoggerUtil.logInfo(className, "Second tab is closing");
				driver.close();
			} catch (NoSuchWindowException e) {
				LoggerUtil.logInfo(className, "Second tab is already closed");
			}
		} else {
			LoggerUtil.logInfo(className, "Second tab is not available");
		}
	}

	public static void switchToThirdTab(WebDriver driver) {

		Set<String> windowHandles = driver.getWindowHandles();
		String[] handlesArray = new String[windowHandles.size()];
		handlesArray = windowHandles.toArray(handlesArray);

		if (handlesArray.length >= 3) {
			String thirdTab = handlesArray[2];
			driver.switchTo().window(thirdTab);
		} else {
			openNewTab();
		}
	}

	public static void switchToThirdTabAndClose(WebDriver driver) {

		Set<String> windowHandles = driver.getWindowHandles();
		String[] handlesArray = new String[windowHandles.size()];
		handlesArray = windowHandles.toArray(handlesArray);

		if (handlesArray.length >= 3) {
			String thirdTab = handlesArray[2];
			driver.switchTo().window(thirdTab);
			driver.close();

		} else {
			LoggerUtil.logInfo(className, "third tab is already closed");
		}
	}
	
	public static void switchToTab(int indx, Class<?> className) {

		Set<String> windowHandles = driver.getWindowHandles();
		String[] handlesArray = new String[windowHandles.size()];
		handlesArray = windowHandles.toArray(handlesArray);

		if (handlesArray.length >= indx) {
			String tab = handlesArray[indx-1];
			driver.switchTo().window(tab);
			
			LoggerUtil.logInfo(className, "Switch to "+indx+"nd tab");

		} else {
			openNewTab();
			LoggerUtil.logInfo(className, "Open new "+indx+"nd tab");

		}
	}
	
	public static void switchToTabAndClose(int indx, Class<?> className) {

		Set<String> windowHandles = driver.getWindowHandles();
		String[] handlesArray = new String[windowHandles.size()];
		handlesArray = windowHandles.toArray(handlesArray);

		if (handlesArray.length >= indx) {
			String tab = handlesArray[indx-1];
			try {
				driver.switchTo().window(tab);
				LoggerUtil.logInfo(className, indx+"nd tab is closing");
				driver.close();
			} catch (NoSuchWindowException e) {
				LoggerUtil.logInfo(className, indx+"nd tab is already closed");
			}
		} else {
			LoggerUtil.logInfo(className, indx+"nd tab is not available");
		}
	}

	public static void switchToFrame() {

		try {
			driver.switchTo().frame("main");
			DriverFocus = "Frame";
		} catch (Exception e) {
			// TODO: handle exception
			driver.switchTo().defaultContent();
			driver.switchTo().frame("main");
		}
	}

	public static void switchToDefaultContent() {

		driver.switchTo().defaultContent();
		DriverFocus = "DefaultContent";
	}

	public static void switchToProperContext(String DriverFocus) {

		try {
			if (DriverFocus.equalsIgnoreCase("Frame")) {
				switchToFrame();
			} else if (DriverFocus.equalsIgnoreCase("DefaultContent")) {
				switchToDefaultContent();
			}
		} catch (Exception e) {
			System.out.println("Frame context switching failed: " + e.getMessage());
		}
	}
	
	public static void alert_Accept() throws Exception {

		String message = "Empty";
		try {
			message = driver.switchTo().alert().getText();
			driver.switchTo().alert().accept();
			if (!message.equals("Empty")) {
				System.out.println("Alert Message:" + message);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	public static void resettData() {

		testResult.setFailedScreenShotReference("");
		testResult.setDateOfExecution("");
		testResult.setReasonForFailure("");
		testResult.setResultStatus("");
		testResult.setTotalTimeTaken(0);

		// testData.setBrowser("");
		// testData.setComplexity("");
		// testData.setTestCaseID("");
		// testData.setTestCaseSummary("");
		// testData.setTestSet("");

	}
	
	public enum WaitType {
	    PAGELOAD, CLICKABLE, PRESENCE, VISIBILITY, NOTPRESENT
	}
	
	public static void waitForConditionByLocator(WaitType waitType, By locator, long timeoutInSeconds) {
	    Instant startTime = Instant.now();

	    try {
	        Wait<WebDriver> wait = new FluentWait<>(driver)
	                .withTimeout(Duration.ofSeconds(timeoutInSeconds))
	                .pollingEvery(Duration.ofSeconds(1))
	                .ignoring(NoSuchElementException.class);

	        switch (waitType) {
	            case PAGELOAD:
	                wait.until(ExpectedConditions.jsReturnsValue("return document.readyState === 'complete'"));
	                wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("body")));
	                break;

	            case CLICKABLE:
	                wait.until(ExpectedConditions.elementToBeClickable(locator));
	                break;

	            case PRESENCE:
	                wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	                break;

	            case VISIBILITY:
	                wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	                break;

	            case NOTPRESENT:
	                wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	                break;

	            default:
	                throw new IllegalArgumentException("Unsupported WaitType: " + waitType);
	        }

	        logSuccess(locator, waitType, startTime);
	    } catch (Exception e) {
	        logFailure(locator, waitType, startTime, e);
	    }
	}

	private static void logSuccess(By locator, WaitType waitType, Instant startTime) {
	    Instant endTime = Instant.now();
	    long secondsElapsed = Duration.between(startTime, endTime).getSeconds();
	    System.out.println(locator + " " + waitType + " condition confirmed after " + secondsElapsed + " seconds.");
	}
	
	private static void logFailure(By locator, WaitType waitType, Instant startTime, Exception e) {
	    Instant endTime = Instant.now();
	    long secondsElapsed = Duration.between(startTime, endTime).getSeconds();
	    
	    System.out.println(locator + " " + waitType + " condition NOT met in " + secondsElapsed + " seconds.");
	    
	    LoggerUtil.logError(className, 
	        "Condition '" + waitType + "' NOT met for locator: " + locator + " within " + secondsElapsed + " seconds.", 
	        e);
	}

	public static void waitForElementToBeVisible(WebElement element, int timeoutInSeconds) {

		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
			wait.until(ExpectedConditions.visibilityOf(element));

		} catch (Exception e) {
			try {
				WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
				wait1.until(ExpectedConditions.visibilityOf(element));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}

	}

	public static WebElement waitForElementWithFluentWait(WebDriver driver, final By locator, int timeInSeconds) {

		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(timeInSeconds))
				.pollingEvery(Duration.ofSeconds(1)).ignoring(NoSuchElementException.class);

		WebElement element = wait.until(new Function<WebDriver, WebElement>() {
			public WebElement apply(WebDriver driver) {
				return driver.findElement(locator);
			}
		});
		return element;
	}

	public static void scrollToOurWebElement(By locator, String Message, Class<?> className) {

		//waitForConditionByLocator("presence", locator, 30);
		waitForConditionByLocator(WaitType.PRESENCE, locator, 30);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({block: 'start', behavior: 'smooth'});",
				driver.findElement(locator));
		LoggerUtil.logInfo(className, Message);
	}

	public static void scrollDown(int pixels, String Message, Class<?> className) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0," + pixels + ");");
		LoggerUtil.logInfo(className, Message);
	}

	public static void scrollRight(String Message, Class<?> className) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(500, 0);");
		LoggerUtil.logInfo(className, Message);
	}

	public static void scrollleft(String Message, Class<?> className) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500);");
		LoggerUtil.logInfo(className, Message);
	}

	public static void zoomIntoElementAndHighlight(By locator) {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement targetElement = driver.findElement(locator);
		String originalOutline = (String) js.executeScript("return arguments[0].style.outline;", targetElement);
		js.executeScript("arguments[0].style.transform='scale(1.5)';", targetElement);
		js.executeScript("arguments[0].style.outline='2px solid rgba(0, 255, 0, 0.5)';", targetElement);

		try {
			TimeUnit.SECONDS.sleep(5);
			String imagePath = takeScreenshot(driver, className.getName());
			ReportUtil.attachScreenshot(ReportUtil.test, imagePath, false);

		} catch (Exception e) {
			e.printStackTrace();
		}

		revertOutline(targetElement, originalOutline);
		resetZoom();
	}

	public static void revertOutline(WebElement element, String originalOutline) {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].style.outline='" + originalOutline + "';", element);
	}

	public static void resetZoom() {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("document.querySelectorAll('*').forEach(el => el.style.removeProperty('transform'));");
	}

	public static void drawBorder(WebElement element) {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].style.border='3px solid red'", element);
	}

	public static String getTitleByJS() {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		String title = js.executeScript("return document.title;").toString();
		return title;
	}

	public static void generateAlert(String message) {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("alert('" + message + "')");
	}

	public static void refreshBrowserByJS() {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("history.go(0)");
	}

	public static void scrollPageDown() {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
	}

	public static void scrollPageUp() {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
	}

	public static void zoomPageByJS() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("document.body.style.zoom='50%'");
	}

	public static void flash(WebElement element) {
		
		String bgcolor = element.getCssValue("backgroundColor");
		for (int i = 0; i < 50; i++) {
			changeColor("#000000", element); // 1
			changeColor(bgcolor, element); // 2
		}
	}

	public static void changeColor(String color, WebElement element) {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].style.backgroundColor = '" + color + "'", element);
		try {
			Thread.sleep(20);
		} catch (InterruptedException e) {

		}
	}

	public static void scrollIntoView(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}

	public static String takeScreenshot(WebDriver driver, String testCaseID) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
		String path = new File("").getAbsolutePath();
		String screenshotPath = path + "/Screenshots/";

		// Ensure that the screenshotPath ends with a file separator ("/" or "\")
		if (!screenshotPath.endsWith(File.separator)) {
			screenshotPath += File.separator;
		}

		// Define the file name with the timestamp and test case ID
		String fileName = testCaseID + timeStamp + ".jpg";
		String filePath = screenshotPath + fileName;

		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File des = new File(filePath);
		FileUtils.copyFile(src, des);

		// Read the saved file as byte array
		byte[] fileContent = FileUtils.readFileToByteArray(des);

		// Convert the byte array to Base64 encoding
		String base64EncodedImage = Base64.getEncoder().encodeToString(fileContent);

		return base64EncodedImage; // Return the Base64-encoded image data
	}

	public static int getExecutionsNumber(String sheetName) {

		try {
			String path = new File("").getAbsolutePath();
			path = path + getValue("DataSheetPath");
			FileInputStream fileInputStream = new FileInputStream(path);
			XSSFWorkbook workbook = new XSSFWorkbook(fileInputStream);
			XSSFSheet worksheet = workbook.getSheet(sheetName);
			int rowCount = worksheet.getLastRowNum();
			workbook.close();
			return rowCount;
		} catch (Exception e) {
			LoggerUtil.errorLog(ReusableMethods.class, e.getMessage(), e);
			return 0; // or handle the exception accordingly
		}
	}

	private static String evaluateFormulaCell(Cell cell) {
		
		try {
			FormulaEvaluator evaluator = cell.getSheet().getWorkbook().getCreationHelper().createFormulaEvaluator();
			CellValue cellValue = evaluator.evaluate(cell);
			return getCellValueAsString(cellValue);
		} catch (Exception e) {
			LoggerUtil.errorLog(ReusableMethods.class, e.getMessage(), e);
			return "";
		}
	}

	private static String getNumericCellValue(Cell cell) {
		
		if (DateUtil.isCellDateFormatted(cell)) {
			return formatDate(cell.getDateCellValue());
		} else {
			return String.valueOf(cell.getNumericCellValue());
		}
	}

	public static String getCellData(Sheet sheet, int rowNum, int colNum) {

		try {
			Row row = sheet.getRow(rowNum);
			if (row == null) {
				return "";
			}

			Cell cell = row.getCell(colNum, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);

			switch (cell.getCellType()) {

			case FORMULA:
				return evaluateFormulaCell(cell);
			case NUMERIC:
				return getNumericCellValue(cell);
			case STRING:
				return cell.getStringCellValue();
			default:
				return "";
			}
		} catch (Exception e) {
			LoggerUtil.errorLog(ReusableMethods.class, e.getMessage(), e);
			return "";
		}
	}

	public static List<Map<String, String>> dataSupplier(String sheetName) {

		try {
			String path = new File("").getAbsolutePath();
			path = path + getValue("excelDataSheet");
			FileInputStream fileInputStream = new FileInputStream(path);
			XSSFWorkbook workbook = new XSSFWorkbook(fileInputStream);
			XSSFSheet worksheet = workbook.getSheet(sheetName);
			int rows = worksheet.getPhysicalNumberOfRows();
			int cells = worksheet.getRow(0).getLastCellNum();
			List<Map<String, String>> dataList = new ArrayList<>();

			for (int i = 1; i < rows; i++) {
				Map<String, String> datamap = new HashMap<>();
				for (int j = 0; j < cells; j++) {
					String header = getCellData(worksheet, 0, j).toString();
					String value = getCellData(worksheet, i, j).toString();

					// Check if the value is not null or empty before adding to the map
					if (value != null && !value.isEmpty()) {
						datamap.put(header, value);
					}
				}
				dataList.add(datamap);
			}

			workbook.close();
			System.out.println(dataList); // Print the data for debugging
			return dataList;
		} catch (Exception e) {
			LoggerUtil.errorLog(ReusableMethods.class, e.getMessage(), e);
			return Collections.emptyList(); // Return an empty list in case of an exception
		}
	}

	private static String formatDate(Date dateValue) {
		
		try {
			SimpleDateFormat outputFormat = new SimpleDateFormat("MM/dd/yyyy");
			return outputFormat.format(dateValue);
		} catch (Exception e) {
			LoggerUtil.errorLog(ReusableMethods.class, e.getMessage(), e);
			return "";
		}
	}

	private static String getCellValueAsString(CellValue cellValue) {
		
		switch (cellValue.getCellType()) {
		
		case BOOLEAN:
			return String.valueOf(cellValue.getBooleanValue());
		case NUMERIC:
			return String.valueOf(cellValue.getNumberValue());
		case STRING:
			return cellValue.getStringValue();
		default:
			return "";
		}
	}

	public void writeCellValue(String filePath, String sheetName, int rowNumber, int columnNumber, String value) {

		try (FileInputStream fis = new FileInputStream(filePath); Workbook workbook = new XSSFWorkbook(fis)) {
			Sheet sheet = workbook.getSheet(sheetName);
			if (sheet == null) {
				sheet = workbook.createSheet(sheetName);
			}
			Row row = sheet.getRow(rowNumber);
			if (row == null) {
				row = sheet.createRow(rowNumber);
			}
			Cell cell = row.getCell(columnNumber);
			if (cell == null) {
				cell = row.createCell(columnNumber);
			}
			cell.setCellValue(value);
			try (FileOutputStream fos = new FileOutputStream(filePath)) {
				workbook.write(fos);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public String getCellValue(String filePath, String sheetName, int rowNumber, int columnNumber) {
		
		try (FileInputStream fis = new FileInputStream(filePath); Workbook workbook = new XSSFWorkbook(fis)) {

			Sheet sheet = workbook.getSheet(sheetName);
			if (sheet == null) {
				return null; // Sheet doesn't exist
			}

			Row row = sheet.getRow(rowNumber);
			if (row == null) {
				return null; // Row doesn't exist
			}

			Cell cell = row.getCell(columnNumber);
			if (cell == null) {
				return null; // Cell doesn't exist
			}

			return getCellAsString(cell);
		} catch (IOException e) {
			e.printStackTrace();
		}

		return null;
	}

	private String getCellAsString(Cell cell) {
		
		if (cell == null) {
			return ""; // or return null, depending on your use case
		}

		String cellValue = "";
		switch (cell.getCellType()) {
		case STRING:
			cellValue = cell.getStringCellValue().trim();
			cellValue = cellValue.replaceAll("\\p{C}", ""); // Remove non-printable characters
			break;
		case NUMERIC:
			cellValue = String.valueOf(cell.getNumericCellValue()).trim();
			break;
		case BOOLEAN:
			cellValue = String.valueOf(cell.getBooleanCellValue()).trim();
			break;
		case BLANK:
			// Handle blank cells as needed
			break;
		// Handle other cell types if necessary

		}
		return cellValue;
	}

	public static void getTestDataWithTestCaseID(String testCaseID) {
		Row row;
		boolean found = false;
		testData = new TestData();
		String path = new File("").getAbsolutePath();
		// Get the path of the test data file
		String testDataFilePath = path + "/ExcelDataSheet/TestDataCP.xls";

		try {
			FileInputStream fis = new FileInputStream(testDataFilePath);
			Workbook workbook = WorkbookFactory.create(fis);
			sheet = workbook.getSheet("TestData_Showing");

			Iterator<Row> rowIterator = sheet.iterator();
			while (rowIterator.hasNext()) {
				row = rowIterator.next();
				if (row.getCell(1).getStringCellValue().equalsIgnoreCase(testCaseID)) {
					Iterator<Cell> cellIterator = row.cellIterator();
					ArrayList<String> currentRowData = new ArrayList<>();
					found = true;
					while (cellIterator.hasNext()) {
						Cell cell = cellIterator.next();
						String cellData = "";
						switch (cell.getCellType()) {
						case FORMULA:
							cellData = "" + cell.getCellFormula();
							break;
						case NUMERIC:
							cellData = "" + Double.toString(cell.getNumericCellValue());
							break;
						case STRING:
							cellData = "" + cell.getStringCellValue();
							break;
						default:
							break;
						}
						currentRowData.add(cellData);
					}
					// Cell Iterator
					testData.setTestSet(currentRowData.get(0));
					testData.setTestCaseID(currentRowData.get(1));
					testData.setTestCaseSummary(currentRowData.get(2));
					testData.setComplexity(currentRowData.get(3));
					testData.setEstimatedTime(currentRowData.get(4));
					System.out.println(currentRowData.get(3));
					break;
				}
			} // End if Found a row

			fis.close();
		} catch (Exception e) {
			LoggerUtil.errorLog(ReusableMethods.class, e.getMessage(), e);
			LoggerUtil.infoLog(ReusableMethods.class, e.getMessage());
		}
		if (!found) {
			LoggerUtil.errorLog1(ReusableMethods.class, "No data found with the given key!!");
		}
	} // End of getSheetData

	public static Object[][] getExcelData(String filePath, String sheetName) {
		
		Object[][] testData = null;
		try {
			FileInputStream file = new FileInputStream(filePath);
			Workbook workbook = new XSSFWorkbook(file);
			Sheet sheet = workbook.getSheet(sheetName);

			int rowCount = sheet.getLastRowNum();
			int colCount = sheet.getRow(0).getLastCellNum();

			testData = new Object[rowCount][colCount];

			for (int i = 1; i <= rowCount; i++) {
				Row row = sheet.getRow(i);
				for (int j = 0; j < colCount; j++) {
					Cell cell = row.getCell(j);
					testData[i - 1][j] = getCellValue(cell);
				}
			}

			workbook.close();
			file.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return testData;
	}

	public static Object getCellValue(Cell cell) {
		
		Object value = null;
		if (cell != null) {
			switch (cell.getCellType()) {
			case STRING:
				value = cell.getStringCellValue();
				break;
			case NUMERIC:
				value = cell.getNumericCellValue();
				break;
			case BOOLEAN:
				value = cell.getBooleanCellValue();
				break;
			case BLANK:
				value = "";
				break;
			default:
				value = "";
				break;
			}
		}
		return value;
	}

	public static List<Object[]> getTestCases(String filePath, String sheetName) {
		
		List<Object[]> testData = new ArrayList<>();
		try (FileInputStream fis = new FileInputStream(filePath); Workbook workbook = getWorkbook(fis, filePath)) {
			Sheet sheet = workbook.getSheet(sheetName);
			Iterator<Row> rowIterator = sheet.iterator();

			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				List<Object> rowData = new ArrayList<>();
				Iterator<Cell> cellIterator = row.cellIterator();

				while (cellIterator.hasNext()) {
					Cell cell = cellIterator.next();
					rowData.add(cell.toString());
				}

				testData.add(rowData.toArray());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return testData;
	}

	public static Workbook getWorkbook(FileInputStream fis, String filePath) throws IOException {
		
		Workbook workbook;
		if (filePath.endsWith(".xlsx")) {
			workbook = new XSSFWorkbook(fis);
		} else if (filePath.endsWith(".xls")) {
			workbook = new HSSFWorkbook(fis);
		} else {
			throw new IllegalArgumentException("Unsupported file format");
		}
		return workbook;
	}

	public static String getValue(String key) {
		
		String path = new File("").getAbsolutePath();
		File file = new File(path + "/src/main/resources/config.properties");
		FileInputStream fileInput = null;
		try {
			fileInput = new FileInputStream(file);
		} catch (Exception e) {
			LoggerUtil.errorLog(ReusableMethods.class, e.getMessage(), e);
		}
		Properties prop = new Properties();

		try {
			prop.load(fileInput);
		} catch (Exception e) {
			LoggerUtil.errorLog(ReusableMethods.class, e.getMessage(), e);
		}

		return prop.getProperty(key);

	}

	public static int getIntValue(String key) {
		
		String path = new File("").getAbsolutePath();
		File file = new File(path + "/src/main/resources/config.properties");
		FileInputStream fileInput = null;

		try {
			fileInput = new FileInputStream(file);
		} catch (Exception e) {
			e.printStackTrace();

		}

		Properties prop = new Properties();

		try {
			prop.load(fileInput);
		} catch (Exception e) {
			e.printStackTrace();

		}

		String value = prop.getProperty(key);

		return Integer.parseInt(value);
	}

	public static String generateRandomNumberAsString(int numberOfDigits) {

		if (numberOfDigits <= 0) {
			throw new IllegalArgumentException("Number of digits should be greater than zero");
		}

		Random random = new Random();
		int min = (int) Math.pow(10, numberOfDigits - 1);
		int max = (int) Math.pow(10, numberOfDigits) - 1;

		int randomNumber = random.nextInt(max - min + 1) + min; // Generates a random integer with the specified number
																// of digits

		return String.valueOf(randomNumber); // Convert the random number to a string
	}

	public static String generateStringFromDateAndMinute() {

		LocalDateTime now = LocalDateTime.now(); // Get current date and time

		// Extract date number and minute number
		int dateNumber = now.getDayOfMonth();
		int minuteNumber = now.getMinute();
		int secondNumber = now.getSecond();

		// Format the date number and minute number as strings
		String dateNumberString = String.valueOf(dateNumber);
		String minuteNumberString = String.valueOf(minuteNumber);
		String secondNumberString = String.valueOf(secondNumber);

		// Concatenate the date number and minute number
		String sendKeysString = dateNumberString + minuteNumberString + secondNumberString;

		return sendKeysString;
	}

	public static String generateRandomString(int RANDOM_STRING_LENGTH) {

		StringBuffer randStr = new StringBuffer();
		String CHAR_LIST = "ABCDE";
		for (int i = 0; i < RANDOM_STRING_LENGTH; i++) {
			int index = (int) (CHAR_LIST.length() * Math.random());
			randStr.append(CHAR_LIST.charAt(index));
		}
		return randStr.toString();
	}

	public static String generateRandomAlphanumeric(int length) {

		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		StringBuilder sb = new StringBuilder(length);
		Random random = new Random();

		for (int i = 0; i < length; i++) {
			int index = random.nextInt(characters.length());
			sb.append(characters.charAt(index));
		}

		return sb.toString();
	}

	public static String getDateTime() {
		Date date = new Date();
		DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");

		return dateFormat.format(date);
	}
	
	public static void searchAndDownloadImage(WebDriver driver, String searchTerm, String savePath)
			throws InterruptedException {

		driver.get("https://www.google.com");
		WebElement searchBox = driver.findElement(By.name("q"));
		searchBox.sendKeys(searchTerm);
		searchBox.sendKeys(Keys.RETURN);
		WebElement imagesTab = driver.findElement(By.linkText("Images"));
		imagesTab.click();
		WebElement firstImage = driver.findElement(By.cssSelector("img.Q4LuWd"));
		firstImage.click();

		executionDelay(2000); // Wait for a moment to ensure the image loads
		downloadImage(driver, savePath);
	}

	private static void downloadImage(WebDriver driver, String savePath) {

		try {
			WebElement imageElement = driver
					.findElement(By.xpath("//div[@class='isv-r PNCib ViTmJb BUooTd fT6ABc']//a[@role='button']"));
			String imageUrl = imageElement.getAttribute("href");
			downloadFile(imageUrl, savePath);
			switchToSecondTabAndClose(driver);

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	private static void downloadFile(String fileUrl, String savePath) {
		try {
			URL url = new URL(fileUrl);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET");

			int responseCode = connection.getResponseCode();
			if (responseCode == HttpURLConnection.HTTP_OK) {
				try (InputStream in = connection.getInputStream()) {
					Path path = Paths.get(savePath);

					// Attempt to create the directory if it doesn't exist
					if (!Files.exists(path.getParent())) {
						Files.createDirectories(path.getParent());
					}

					// Create the file with the specified name in the directory
					Files.copy(in, path, StandardCopyOption.REPLACE_EXISTING);

					System.out.println("File downloaded successfully!");
				}
			} else {
				System.out.println("Failed to download file. HTTP response code: " + responseCode);
			}

			connection.disconnect();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void toggleCheckboxbyJs(WebElement checkbox) {

		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		boolean isSelected = (Boolean) jsExecutor.executeScript("return arguments[0].checked", checkbox);

		if (isSelected) {
			System.out.println("Checkbox is already selected.");
		} else {
			checkbox.click();
		}
	}

	public static void toggleCheckbox(WebElement checkbox, Class<?> className) {

		String checkedValue = checkbox.getAttribute("icon");
		System.out.println("Checked value: " + checkedValue); // Debug statement

		if (!"Gridcheck".equalsIgnoreCase(checkedValue) && !"true".equalsIgnoreCase(checkedValue)) {
			ClickElementValueWithJS(checkbox, "Verify and clicked the checkbox.", className);
		} else {
			LoggerUtil.logInfo(className, "Checkbox is already checked.");
		}
	}

	public static void toggleCheckboxUncheck(WebElement checkbox, Class<?> className) {

		String checkedValue = checkbox.getAttribute("icon");
		System.out.println("Checked value: " + checkedValue); // Debug statement

		if ("GridCheck".equalsIgnoreCase(checkedValue)) {
			ClickElementValueWithJS(checkbox, "Verify and clicked the checkbox.", className);
		} else {
			LoggerUtil.logInfo(className, "Checkbox is already unchecked.");
		}
	}

	public static String getFieldValueFromJsonCustomer(String jsonData, String logArrayKey, String logFieldKey,
			String fieldName) {
		String fieldValue = "";
		try {
			JsonObject acumaticaJsonObject = new Gson().fromJson(jsonData, JsonObject.class);
			JsonArray logArray = acumaticaJsonObject.getAsJsonArray(logArrayKey);
			if (logArray != null && logArray.size() > 0) {
				JsonObject logObject = logArray.get(0).getAsJsonObject();
				JsonArray fieldArray = logObject.getAsJsonArray(logFieldKey);
				for (JsonElement fieldElement : fieldArray) {
					JsonObject fieldObject = fieldElement.getAsJsonObject();
					if (fieldObject.get("Field").getAsString().equals(fieldName)) {
						fieldValue = fieldObject.get("Value").getAsString();
						break;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return fieldValue;
	}

	public static String getFieldValueFromJsonOrderStatus(String jsonData, String logArrayKey, String logFieldKey,
			String fieldName) {
		try {
			ObjectMapper objectMapper = new ObjectMapper();
			JsonNode rootNode = objectMapper.readTree(jsonData);

			JsonNode orderNode = rootNode.get(logArrayKey).get(0).get(logFieldKey);
			String orderNumber = orderNode.get(fieldName).asText();

			return orderNumber;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public static String getFieldValueFromJsonProduct(String jsonData, String fieldName) {
		String fieldValue = "";
		try {
			JsonElement jsonElement = JsonParser.parseString(jsonData);
			JsonObject acumaticaJsonObject = jsonElement.getAsJsonObject();

			if (acumaticaJsonObject.has("Product")) {
				JsonElement productElement = acumaticaJsonObject.get("Product");
				if (productElement.isJsonArray()) {
					JsonElement firstProduct = productElement.getAsJsonArray().get(0);
					if (firstProduct.isJsonObject()) {
						JsonObject productObject = firstProduct.getAsJsonObject();
						if (productObject.has("GeneralSetting")) {
							JsonObject generalSettingObject = productObject.getAsJsonObject("GeneralSetting");
							if (generalSettingObject.has("General")) {
								JsonElement generalElement = generalSettingObject.get("General");
								if (generalElement.isJsonArray()) {
									JsonElement firstGeneral = generalElement.getAsJsonArray().get(0);
									if (firstGeneral.isJsonObject()) {
										JsonObject generalFieldObject = firstGeneral.getAsJsonObject();
										if (generalFieldObject.has("Field")
												&& generalFieldObject.get("Field").getAsString().equals(fieldName)) {
											fieldValue = generalFieldObject.get("Value").getAsString();
										}
									}
								}
							}
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return fieldValue;
	}

	public List<String> getLogs(WebElement logsContainer) {
		List<String> logs = new ArrayList<>();
		List<WebElement> logElements = logsContainer.findElements(By.tagName("tbody"));

		for (Object logElement : logElements) {
			WebElement webElement = (WebElement) logElement;
			logs.add(webElement.getText());
		}

		return logs;
	}

	public boolean checkIfNewDataPresent(List previousLogs, WebElement logsContainer) {

		List currentLogs = getLogs(logsContainer); // Get the current state of the logs

		// Compare the previous logs with the current logs
		if (!currentLogs.equals(previousLogs)) {
			// New data is present in the logs
			return true;
		} else {
			// No new data found
			return false;
		}
	}

	public static boolean getControls(String suiteName, String controlName) throws Exception {
		boolean isSuiteRun;
		boolean isScriptRun;
		boolean control = false;

		isSuiteRun = isSuiteRunnable(suiteName);
		if (isSuiteRun) {
			isScriptRun = isScriptRunnable(suiteName, controlName);

			if (isScriptRun) {
				control = true;
			}
		} else {
			control = false;
		}

		return control;
	}

	public static boolean isSuiteRunnable(String suiteName) throws Exception {
		boolean isRunnable = false;
		String strVal;

		try {
			String path = new File("").getAbsolutePath();
			strVal = getFlagExcel(path + "/Exceldata_Sheet/CPControlSheet.xlsx", "SuiteControlSheet", suiteName);

			if ("Y".equalsIgnoreCase(strVal)) {
				isRunnable = true;
			} else if ("N".equalsIgnoreCase(strVal) || "NA".equalsIgnoreCase(strVal)) {
				isRunnable = false;
			}
		} catch (Exception e) {
			LoggerUtil.errorLog(ReusableMethods.class, e.getMessage(), e);
			throw e;
		}

		return isRunnable;
	}

	public static boolean isScriptRunnable(String suiteName, String scriptName) throws Exception {
		boolean isRunnable = false;
		String strVal;

		try {
			String path = new File("").getAbsolutePath();
			// Get the path of the test data file

			strVal = getFlagExcel(path + "/Exceldata_Sheet/CPControlSheet.xlsx", suiteName, scriptName);

			if (strVal.equals("")) {
				System.out.println("\n************************************************************************");
				System.out.println("No Data is available for: FunctionalSuite, Script Name: " + scriptName);
				System.out.println("************************************************************************\n");
				isRunnable = false;
			} else if ("Y".equals(strVal)) {
				isRunnable = true;
			} else if ("N".equals(strVal) || "NA".equals(strVal)) {
				isRunnable = false;

			}

		} catch (Exception e) {
			LoggerUtil.errorLog(ReusableMethods.class, e.getMessage(), e);
			throw e;
		}

		return isRunnable;
	}

	public static String getFlagExcel(String filePath, String sheetName, String searchValue) throws Exception {
		String strflag = "NA";
		FileInputStream fis = null;
		Workbook wb = null;
		Sheet sheet = null; // Add this line to initialize the sheet object

		try {
			fis = new FileInputStream(filePath);
			wb = WorkbookFactory.create(fis);

			// Retrieve the sheet by name
			sheet = wb.getSheet(sheetName);

			if (sheet != null) { // Check if sheet is not null
				int sheetSize = sheet.getLastRowNum();
				for (int i = 2; i <= sheetSize; i++) {
					String strVal = sheet.getRow(i).getCell(0).getStringCellValue();
					if (searchValue.equalsIgnoreCase(strVal)) {
						strflag = sheet.getRow(i).getCell(1).getStringCellValue();
						break;
					}
				}
			} else {
				System.out.println("Sheet '" + sheetName + "' does not exist.");
			}
		} catch (Exception e) {
			LoggerUtil.errorLog(ReusableMethods.class, e.getMessage(), e);
			throw e;
		} finally {
			if (wb != null) {
				wb.close();
			}
			if (fis != null) {
				fis.close();
			}
		}

		return strflag;
	}

	public void isCheckboxEnabled(WebElement checkboxId, Class<?> className, String Message) {

		boolean enabled = checkboxId.isEnabled();
		System.out.println(String.valueOf(enabled));
		LoggerUtil.logInfo(className, Message + " Checkbox is selectable: " + String.valueOf(enabled));
	}

	public boolean isCheckboxEnabledBy(By checkboxId, Class<?> className, String Message) {
		boolean enabled = driver.findElement(checkboxId).isEnabled();
		System.out.println(String.valueOf(enabled));
		LoggerUtil.logInfo(className, Message + " Checkbox is selectable: " + String.valueOf(enabled));
		return enabled;
	}

	public static String isSucessPresent(By Locator) throws InterruptedException {
		executionDelay(5000);

		int i = 0;
		while (driver.findElements(Locator).size() == 0) {
			if (i > 1000) {
				break;
			}
			executionDelay(1000);
			i = i + 1;
		}
		executionDelay(1000);
		return driver.findElement(Locator).getAttribute("icon");
	}

	public static void isPresent(By Locator) throws InterruptedException {
		executionDelay(5000);

		int i = 0;
		while (driver.findElements(Locator).size() == 0) {
			if (i > 1000) {
				break;
			}
			executionDelay(1000);
			i = i + 1;
		}
		executionDelay(1000);
	}

	public static void isNotPresent(By Locator) throws InterruptedException {
		executionDelay(5000);
		int i = 0;
		System.out.println(driver.findElements(Locator).size());
		while (driver.findElements(Locator).size() != 0) {
			if (i > 10) {
				break;
			}
			executionDelay(1000);
			i = i + 1;
		}
		System.out.println(driver.findElements(Locator).size());
		executionDelay(1000);
	}

	public static void waitForSpinners(WebDriver driver) {
		// Reduce the timeout to a lower value (e.g., 2 seconds), adjust based on
		// spinner load time
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));

		try {
			// Temporarily set implicit wait to 0 to speed up element presence check
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));

			// Check if the dash-wrapper spinner is present before waiting for its
			// invisibility
			if (driver.findElements(By.xpath("//div[@class='dash-wrapper spinner']")).size() > 0) {
				wait.until(ExpectedConditions
						.invisibilityOfElementLocated(By.xpath("//div[@class='dash-wrapper spinner']")));
			}

			// Check if the frame-shadow spinner is present before waiting for its
			// invisibility
			if (driver.findElements(By.xpath("//div[@class='frame-shadow spinner']")).size() > 0) {
				wait.until(ExpectedConditions
						.invisibilityOfElementLocated(By.xpath("//div[@class='frame-shadow spinner']")));
			}

			// Try to switch to frame only if necessary
			try {
				driver.switchTo().frame("main");
			} catch (Exception e) {
				System.out.println("Frame switch failed or not necessary.");
			}

			try {
				// First, check if the element with 'cursor: wait' is present
				if (driver.findElements(By.xpath("//div[contains(@style,'cursor: wait;')]")).size() > 0) {
					// Then, if present, wait until it's no longer visible (disappears)
					wait.until(ExpectedConditions
							.invisibilityOfElementLocated(By.xpath("//div[contains(@style,'cursor: wait;')]")));
				} else {
					System.out.println("Element with 'cursor: wait' is not present.");
				}
			} catch (Exception e) {
				System.out.println("Error waiting for spinners: " + e.getMessage());
			}

			// Handle frame focus (reuse frame switching logic with optimization)
			if (DriverFocus != null) {
				switchToProperContext(DriverFocus);
			} else {
				switchToDefaultContent();
			}

		} catch (Exception e) {
			System.out.println("Error waiting for spinners: " + e.getMessage());
		} finally {
			// Restore the implicit wait to its original value
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // or your preferred default value
		}
	}
	
	
	
	public static void scrollToOurWebElement(By locator, Class<?> className) {

		waitForConditionByLocator(WaitType.PRESENCE, locator, 30);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({block: 'start', behavior: 'smooth'});",
				driver.findElement(locator));
	}
	
	public static void clearAndEnterLocatorValueByAction(By locator, String testData,
			Class<?> className) throws Exception {

		Actions act = new Actions(driver);
		act.click(driver.findElement(locator)).build().perform();
		executionDelay(2500);
		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).build().perform();
		executionDelay(2500);
		act.sendKeys(Keys.DELETE).build().perform();
		executionDelay(2500);
		act.sendKeys(testData).build().perform();
		alert_Accept();
	}
	
	
	public static void elementLocatorAndEnterTextData(String value, String Message, Class<?> className) throws Exception {
		
		String txt;
		
		for(int i=35;i<=50;i++) {
			
			waitForConditionByLocator(WaitType.PRESENCE, By.xpath("//div[@id='ctl00_phG_tab_t0_grid_headerDiv']/table//thead/tr/td["+i+"]"), 30);
			txt = driver.findElement(By.xpath("//div[@id='ctl00_phG_tab_t0_grid_headerDiv']/table//thead/tr/td["+i+"]")).getText();
			System.out.println(txt);
			waitForConditionByLocator(WaitType.PRESENCE, null, 50);
			
			if(txt.contains(value)) {
				clearAndEnterLocatorValueByAction(By.xpath("//div[@id='ctl00_phG_tab_t0_grid_scrollDiv']/table[1]//tbody/tr[1]/td["+i+"]"), "1",
						"Enter the inventory quantity as: 1", className);
				waitForSpinners(driver);
				waitForConditionByLocator(WaitType.PRESENCE, null, 50);
				performEnterOperationByLocaterAction(By.xpath("//div[@id='ctl00_phG_tab_t0_grid_scrollDiv']/table[1]//tbody/tr[1]/td["+i+"]"));
				waitForConditionByLocator(WaitType.PRESENCE, null, 50);
				
				break;
				
			}
					
			}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
