package com.automation.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Task02_LoginTestNG {
	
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
	private static final String EXPECTED_LOGIN_URL="https://www.saucedemo.com/inventory.html";

    WebDriver driver;

	void login(String user, String pass)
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
	
	String getErrorMessage()
	{
		WebElement actualError=driver.findElement(LOCATOR);
    	String actualErrorMsg=actualError.getText();
    	return actualErrorMsg;
	}

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(BASE_URL);
        
    }

    @Test
    public void validLoginTest() 
    {
    	login(VALID_USERNAME,VALID_PASSWORD);
    	String actualUrl=driver.getCurrentUrl();
    	Assert.assertEquals(actualUrl, EXPECTED_LOGIN_URL);
        
    }
    
    @Test
    public void lockedOutUserTest()
    {
    	login(LOCKED_OUT_USERNAME,VALID_PASSWORD);
    	Assert.assertEquals(getErrorMessage(),ERR_MSG_LOCKED_OUT_USERNAME);    	
    }

    
    @Test
    public void invalidPasswordTest()
    {
    	login(VALID_USERNAME,INVALID_PASSWORD);
    	Assert.assertEquals(getErrorMessage(),ERR_MSG_INVALID_PASSWORD);
    }
    
    
    @Test    
   public void emptyUsernameTest()
   {
    	login(EMPTY_USERNAME,VALID_PASSWORD);
    	Assert.assertEquals(getErrorMessage(),ERR_MSG_EMPTY_USERNAME);
   }
    
    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

}
