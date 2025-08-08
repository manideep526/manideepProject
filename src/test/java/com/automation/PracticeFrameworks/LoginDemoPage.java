package com.automation.PracticeFrameworks;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.reusable.ReusableMethods;
import com.utilities.LoggerUtil;

public class LoginDemoPage extends ReusableMethods {

	public LoginDemoPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void loginWithValidCredentials(WebDriver driver, Map<String, String> map, Class<?> className)
			throws Exception {

		try {
			enterUrl(map.get("url"));
			
			waitForConditionByLocator(WaitType.PRESENCE, LoginLocators.getUserName(), 30);
			clearAndsendKeysBy(LoginLocators.getUserName(), map.get("username"),
					"Enter username as: " + map.get("username"), className);

			waitForConditionByLocator(WaitType.PRESENCE, LoginLocators.getPassword(), 30);
			clearAndsendKeysBy(LoginLocators.getPassword(), map.get("password"),
					"Enter password as: " + map.get("password"), className);

			waitForConditionByLocator(WaitType.PRESENCE, LoginLocators.getLoginBtn(), 30);
			elementClickBy(LoginLocators.getLoginBtn(), "Click on login button", className);

			waitForConditionByLocator(WaitType.PRESENCE, By.xpath("//h6[text()='Dashboard']"), 30);

			if (driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed()) {
				LoggerUtil.logInfo(className, "Login is successfull");

			} else {
				LoggerUtil.logWarning(className, "Login is failed");

			}

			waitForConditionByLocator(WaitType.PRESENCE, LoginLocators.getDropDown(), 30);
			elementClickBy(LoginLocators.getDropDown(), "Click on dropdown button", className);

			waitForConditionByLocator(WaitType.PRESENCE, LoginLocators.getLogoutBtn(), 30);
			elementClickBy(LoginLocators.getLogoutBtn(), "Click on logout button", className);

			waitForConditionByLocator(WaitType.PRESENCE, By.xpath("//img[@alt='company-branding']"), 30);

		} catch (Exception e) {
			// TODO: handle exception
			LoggerUtil.logError(className, "Login with valid details Test Case is failed", e);

		}
	}

	public void loginWithInvalidCredentials(WebDriver driver, Map<String, String> map, Class<?> className)
			throws Exception {

		try {
			try {

				waitForConditionByLocator(WaitType.PRESENCE, By.xpath("//img[@alt='company-branding']"), 30);

				waitForConditionByLocator(WaitType.PRESENCE, LoginLocators.getUserName(), 30);
				clearAndsendKeysBy(LoginLocators.getUserName(), map.get("username"),
						"Enter username as: " + map.get("username"), className);

				waitForConditionByLocator(WaitType.PRESENCE, LoginLocators.getPassword(), 30);
				clearAndsendKeysBy(LoginLocators.getPassword(), map.get("invalidPassword"),
						"Enter password as: " + map.get("invalidPassword"), className);

				waitForConditionByLocator(WaitType.PRESENCE, LoginLocators.getLoginBtn(), 30);
				elementClickBy(LoginLocators.getLoginBtn(), "Click on login button", className);

				waitForConditionByLocator(WaitType.PRESENCE, By.xpath("//p[text()='Invalid credentials']"), 30);

				if (driver.findElement(By.xpath("//p[text()='Invalid credentials']")).isDisplayed()) {
					LoggerUtil.logInfo(className, "Login is unSuccessfull as we entered wrong credentials");

				} else {
					LoggerUtil.logWarning(className, "Login is successfull eventhough we entered wrong credentials");

				}

			} catch (Exception e) {

				enterUrl(map.get("url"));

				waitForConditionByLocator(WaitType.PRESENCE, LoginLocators.getUserName(), 30);
				clearAndsendKeysBy(LoginLocators.getUserName(), map.get("username"),
						"Enter username as: " + map.get("username"), className);

				waitForConditionByLocator(WaitType.PRESENCE, LoginLocators.getPassword(), 30);
				clearAndsendKeysBy(LoginLocators.getPassword(), map.get("password"),
						"Enter password as: " + map.get("invalidPassword"), className);

				waitForConditionByLocator(WaitType.PRESENCE, LoginLocators.getLoginBtn(), 30);
				elementClickBy(LoginLocators.getLoginBtn(), "Click on login button", className);

				waitForConditionByLocator(WaitType.PRESENCE, By.xpath("//p[text()='Invalid credentials']"), 30);

				if (driver.findElement(By.xpath("//p[text()='Invalid credentials']")).isDisplayed()) {
					LoggerUtil.logInfo(className, "Login is unSuccessfull as we entered wrong credentials");

				} else {
					LoggerUtil.logWarning(className, "Login is successfull eventhough we entered wrong credentials");

				}

			}

		} catch (Exception e) {
			// TODO: handle exception
			LoggerUtil.logError(className, "Login with invalid details Test Case is failed", e);

		}
	}

}
