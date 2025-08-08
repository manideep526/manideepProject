package com.pagemanager;

import org.openqa.selenium.WebDriver;

import com.automation.PracticeFrameworks.LoginDemoPage;

public class PageObjectManager {

	
	private LoginDemoPage loginDemoPage;
	 
	public LoginDemoPage getLoginDemoPage(WebDriver driver) {
 
		return (loginDemoPage == null) ? loginDemoPage = new LoginDemoPage(driver)
				: loginDemoPage;
	}
		
	
}
