package com.EasyCal.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.EasyCalculation.Page.LoginEasyCal;

import library.Reusability;
import utility.Helper;

public class TestCases {
	public WebDriver driver;
	
	@Test
	public void CheckValidUser() {
		WebDriver driver =Helper.startBrowser("Chrome", "https://www.login.hiox.com/login");
		
		Reusability.capturedSceenShot(driver, "Step 1. Login to Easy calculation application");
		LoginEasyCal loginPageEasyCal  = PageFactory.initElements(driver, LoginEasyCal.class);
		loginPageEasyCal.login_EasyCal("9740673180", "raghubn@123");
		
		Reusability.capturedSceenShot(driver, "Step 2. Login Of the application");
	}
}
