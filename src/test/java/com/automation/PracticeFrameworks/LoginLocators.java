package com.automation.PracticeFrameworks;

import org.openqa.selenium.By;

public class LoginLocators {
	
	private static By userName = By.xpath("//input[@name='username']");

	public static By getUserName() {
		return userName;
	}

	private static By password = By.xpath("//input[@name='password']");

	public static By getPassword() {
		return password;
	}
	
	private static By loginBtn = By.xpath("//button[text()=' Login ']");

	public static By getLoginBtn() {
		return loginBtn;
	}
	
	private static By dropDown = By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']");

	public static By getDropDown() {
		return dropDown;
	}
	
	private static By logoutBtn = By.xpath("//a[text()='Logout']");

	public static By getLogoutBtn() {
		return logoutBtn;
	}
	
}
