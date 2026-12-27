package com.automation.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Task01_Login {
	
	private static final String BASE_URL="https://www.saucedemo.com";
	private static final String VALID_USERNAME="standard_user";
	private static final String VALID_PASSWORD="secret_sauce";
	private static final String LOCKED_OUT_USERNAME="locked_out_user";
	private static final String INVALID_PASSWORD="password";
	private static final String ERR_MSG_LOCKED_OUT_USERNAME="Epic sadface: Sorry, this user has been locked out.";
	private static final String ERR_MSG_EMPTY_USERNAME="Epic sadface: Username is required";
	private static final String ERR_MSG_INVALID_PASSWORD="Epic sadface: Username and password do not match any user in this service";
	private static final String EMPTY_USERNAME="";
	private static final By LOCATOR=By.cssSelector("[data-test='error']");
	
	static void login(WebDriver driver, String user, String pass)
	{
		WebElement username=driver.findElement(By.id("user-name"));
		username.clear();
		username.sendKeys(user);
		
		WebElement password=driver.findElement(By.id("password"));
		password.clear();
		password.sendKeys(pass);
		
		WebElement loginButton=driver.findElement(By.id("login-button"));
		loginButton.click();
	}

	public static void main(String[] args) 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(BASE_URL);
		
		//TC_LOGIN_01(Valid username and password)
		login(driver,VALID_USERNAME,VALID_PASSWORD);
		String inventoryCheck=driver.getCurrentUrl();
		if(inventoryCheck.contains("inventory"))
		{
			System.out.println("TC_LOGIN_01 Passed");
		}
		else
		{
			System.out.println("TC_LOGIN_01 Failed");
		}
		
		
		//TC_LOGIN_02 ((Locked out username and password)
		driver.manage().deleteAllCookies();
		driver.get(BASE_URL);
		login(driver,LOCKED_OUT_USERNAME,VALID_PASSWORD);
		WebElement lockedErrText=driver.findElement(LOCATOR);
		String actualMsg=lockedErrText.getText();
		if(actualMsg.equals(ERR_MSG_LOCKED_OUT_USERNAME))
		{
			System.out.println("TC_LOGIN_02 Passed");
		}
		else
		{
			System.out.println("TC_LOGIN_02 Failed");
		}
		
		
		//TC_LOGIN_03 (Valid Username and Invalid password)
		driver.manage().deleteAllCookies();
		driver.get(BASE_URL);
		login(driver,VALID_USERNAME,INVALID_PASSWORD);
		WebElement wrongPass=driver.findElement(LOCATOR);
		String actualMsg1=wrongPass.getText();
		if(actualMsg1.equals(ERR_MSG_INVALID_PASSWORD))
		{
			System.out.println("TC_LOGIN_03 Passed");
		}
		else
		{
			System.out.println("TC_LOGIN_03 Failed");
		}
		
		
		//TC_LOGIN_04 (Empty Username and Valid password)
		driver.manage().deleteAllCookies();
		driver.get(BASE_URL);
		login(driver,EMPTY_USERNAME,VALID_PASSWORD);
		WebElement emptyUser=driver.findElement(LOCATOR);
		String actualMsg2=emptyUser.getText();
		if(actualMsg2.equals(ERR_MSG_EMPTY_USERNAME))
		{
			System.out.println("TC_LOGIN_04 Passed");
		}
		else
		{
			System.out.println("TC_LOGIN_04 Failed");
		}
		
		driver.quit();
	}

}


