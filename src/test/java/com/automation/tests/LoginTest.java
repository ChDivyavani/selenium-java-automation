package com.automation.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.automation.pages.LoginPage;

public class LoginTest 
{
	private static final String BASE_URL="https://www.saucedemo.com";
	private static final String VALID_USERNAME="standard_user";
	private static final String VALID_PASSWORD="secret_sauce";
	private static final String LOCKED_OUT_USERNAME="locked_out_user";
	private static final String INVALID_PASSWORD="password";
	private static final String ERR_MSG_LOCKED_OUT_USERNAME="Epic sadface: Sorry, this user has been locked out.";
	private static final String ERR_MSG_EMPTY_USERNAME="Epic sadface: Username is required";
	private static final String ERR_MSG_INVALID_PASSWORD="Epic sadface: Username and password do not match any user in this service";
	private static final String EMPTY_USERNAME="";
	private static final String EXPECTED_LOGIN_URL="https://www.saucedemo.com/inventory.html";

	
	private WebDriver driver;
	private LoginPage loginPage;
	
	@BeforeMethod
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(BASE_URL);
		loginPage=new LoginPage(driver);
		
	}
	
	@Test
	public void validLoginTest()
	{
		loginPage.login(VALID_USERNAME,VALID_PASSWORD);
		Assert.assertEquals(driver.getCurrentUrl(), EXPECTED_LOGIN_URL);
	}
	
	
	@Test
	public void lockedOutUserTest()
	{
		loginPage.login(LOCKED_OUT_USERNAME, VALID_PASSWORD);
		Assert.assertEquals(loginPage.getErrorMessage(), ERR_MSG_LOCKED_OUT_USERNAME);
	}
	
	@Test
	public void emptyUsernameTest()
	{
		loginPage.login(EMPTY_USERNAME, VALID_PASSWORD);
		Assert.assertEquals(loginPage.getErrorMessage(), ERR_MSG_EMPTY_USERNAME);
	}
	
	@Test
	public void invalidPasswordTest()
	{
		loginPage.login(VALID_USERNAME, INVALID_PASSWORD);
		Assert.assertEquals(loginPage.getErrorMessage(), ERR_MSG_INVALID_PASSWORD);
	}
	
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
}
