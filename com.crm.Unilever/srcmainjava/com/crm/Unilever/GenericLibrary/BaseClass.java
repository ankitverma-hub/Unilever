package com.crm.Unilever.GenericLibrary;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import objectRepository.Homepage;
import objectRepository.LoginPage;

public class BaseClass {
	public static WebDriver driver;
	
	SeleniumUtility s =new SeleniumUtility();
	
	Homepage hp = new Homepage(driver);
	
	FileUtils f = new FileUtils();
	
	@BeforeSuite
	public void connectDB() {
		Reporter.log("Database-Connected",true);
	}
	@BeforeTest
	public void launchBrowser() throws IOException {
		driver=new ChromeDriver();
		s.maximize(driver);
		s.implicitlyWait(driver);
		String URL = f.readDataFromPropertyFile("url");
		driver.get(URL);
	}
	@BeforeMethod
	public void login() throws IOException {
		LoginPage lp = new LoginPage(driver);
		String UN = f.readDataFromPropertyFile("username");
		String PW = f.readDataFromPropertyFile("password");
		lp.logIn(driver, UN, PW);
	}
	@AfterMethod
	public void logOutFromVtiger() {
		hp.logout(driver);
	}
	@AfterTest
	public void closedBrowser() {
		s.closeBrowser(driver);
	}
	@AfterSuite
	public void diconnectDB() {
		Reporter.log("database disconnect",true);
	}
}
